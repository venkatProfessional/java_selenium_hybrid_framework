import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { useApp } from '../../contexts/AppContext';
import {
  HeartIcon,
  ShoppingCartIcon,
  EyeIcon,
  StarIcon,
  ScaleIcon
} from '@heroicons/react/24/outline';
import { HeartIcon as HeartSolidIcon } from '@heroicons/react/24/solid';

const ProductCard = ({ product, showQuickView = true, className = '' }) => {
  const { t } = useTranslation();
  const { state, actions } = useApp();
  const navigate = useNavigate();
  const [imageLoaded, setImageLoaded] = useState(false);
  const [imageError, setImageError] = useState(false);

  // Check if product is in wishlist
  const isInWishlist = state.wishlist.some(item => item.productId === product.id);
  
  // Check if product is in compare list
  const isInCompare = state.compareProducts.includes(product.id);
  
  // Calculate discount percentage
  const discountPercentage = product.originalPrice 
    ? Math.round(((product.originalPrice - product.price) / product.originalPrice) * 100)
    : 0;

  // Handle add to cart
  const handleAddToCart = (e) => {
    e.preventDefault();
    e.stopPropagation();
    
    if (product.stock === 0) {
      actions.addNotification({
        type: 'error',
        message: 'This product is out of stock'
      });
      return;
    }

    const cartItem = {
      productId: product.id,
      quantity: 1,
      variants: {},
      addedAt: new Date().toISOString()
    };

    actions.addToCart(cartItem);
    actions.addNotification({
      type: 'success',
      message: `${product.name} added to cart`
    });
  };

  // Handle add to wishlist
  const handleToggleWishlist = (e) => {
    e.preventDefault();
    e.stopPropagation();

    if (isInWishlist) {
      const wishlistItem = state.wishlist.find(item => item.productId === product.id);
      if (wishlistItem) {
        actions.removeFromWishlist(wishlistItem.id);
        actions.addNotification({
          type: 'info',
          message: `${product.name} removed from wishlist`
        });
      }
    } else {
      const wishlistItem = {
        productId: product.id,
        variants: {},
        addedAt: new Date().toISOString()
      };
      actions.addToWishlist(wishlistItem);
      actions.addNotification({
        type: 'success',
        message: `${product.name} added to wishlist`
      });
    }
  };

  // Handle add to compare
  const handleToggleCompare = (e) => {
    e.preventDefault();
    e.stopPropagation();

    if (isInCompare) {
      actions.removeFromCompare(product.id);
      actions.addNotification({
        type: 'info',
        message: `${product.name} removed from comparison`
      });
    } else {
      if (state.compareProducts.length >= 4) {
        actions.addNotification({
          type: 'warning',
          message: 'You can compare maximum 4 products'
        });
        return;
      }
      actions.addToCompare(product.id);
      actions.addNotification({
        type: 'success',
        message: `${product.name} added to comparison`
      });
    }
  };

  // Handle quick view
  const handleQuickView = (e) => {
    e.preventDefault();
    e.stopPropagation();
    navigate(`/products/${product.id}?quickview=true`);
  };

  // Handle product click
  const handleProductClick = () => {
    actions.addToRecentlyViewed(product.id);
  };

  // Get stock status
  const getStockStatus = () => {
    if (product.stock === 0) {
      return { text: t('outOfStock'), color: 'text-red-600 dark:text-red-400' };
    } else if (product.stock <= 10) {
      return { text: t('lowStock'), color: 'text-yellow-600 dark:text-yellow-400' };
    }
    return { text: t('inStock'), color: 'text-green-600 dark:text-green-400' };
  };

  const stockStatus = getStockStatus();

  return (
    <div className={`card group hover:shadow-lg transition-all duration-300 ${className}`}>
      <Link to={`/products/${product.id}`} onClick={handleProductClick}>
        {/* Image container */}
        <div className="relative aspect-square overflow-hidden bg-gray-100 dark:bg-gray-700">
          {/* Discount badge */}
          {discountPercentage > 0 && (
            <div className="absolute top-2 left-2 z-10">
              <span className="bg-red-500 text-white text-xs font-bold px-2 py-1 rounded-full">
                -{discountPercentage}%
              </span>
            </div>
          )}

          {/* Stock badge */}
          {product.stock === 0 && (
            <div className="absolute top-2 right-2 z-10">
              <span className="bg-gray-800 text-white text-xs font-bold px-2 py-1 rounded-full">
                {t('outOfStock')}
              </span>
            </div>
          )}

          {/* Product image */}
          <div className="relative w-full h-full">
            {!imageLoaded && !imageError && (
              <div className="absolute inset-0 bg-gray-200 dark:bg-gray-700 animate-pulse" />
            )}
            
            {imageError ? (
              <div className="absolute inset-0 flex items-center justify-center bg-gray-100 dark:bg-gray-700">
                <div className="text-center text-gray-400">
                  <div className="w-16 h-16 bg-gray-300 dark:bg-gray-600 rounded-lg mx-auto mb-2" />
                  <span className="text-sm">No Image</span>
                </div>
              </div>
            ) : (
              <img
                src={product.image}
                alt={product.name}
                className={`w-full h-full object-cover transition-all duration-300 group-hover:scale-105 ${
                  imageLoaded ? 'opacity-100' : 'opacity-0'
                }`}
                onLoad={() => setImageLoaded(true)}
                onError={() => setImageError(true)}
                loading="lazy"
              />
            )}
          </div>

          {/* Overlay actions */}
          <div className="absolute inset-0 bg-black bg-opacity-0 group-hover:bg-opacity-20 transition-all duration-300 flex items-center justify-center opacity-0 group-hover:opacity-100">
            <div className="flex space-x-2">
              {/* Quick view */}
              {showQuickView && (
                <button
                  onClick={handleQuickView}
                  className="p-2 bg-white dark:bg-gray-800 rounded-full shadow-lg hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors"
                  aria-label={t('quickView')}
                >
                  <EyeIcon className="h-5 w-5 text-gray-600 dark:text-gray-400" />
                </button>
              )}

              {/* Add to wishlist */}
              <button
                onClick={handleToggleWishlist}
                className={`p-2 rounded-full shadow-lg transition-colors ${
                  isInWishlist
                    ? 'bg-red-500 text-white'
                    : 'bg-white dark:bg-gray-800 hover:bg-gray-50 dark:hover:bg-gray-700'
                }`}
                aria-label={isInWishlist ? 'Remove from wishlist' : t('addToWishlist')}
              >
                {isInWishlist ? (
                  <HeartSolidIcon className="h-5 w-5" />
                ) : (
                  <HeartIcon className="h-5 w-5 text-gray-600 dark:text-gray-400" />
                )}
              </button>

              {/* Add to compare */}
              <button
                onClick={handleToggleCompare}
                className={`p-2 rounded-full shadow-lg transition-colors ${
                  isInCompare
                    ? 'bg-blue-500 text-white'
                    : 'bg-white dark:bg-gray-800 hover:bg-gray-50 dark:hover:bg-gray-700'
                }`}
                aria-label={isInCompare ? 'Remove from comparison' : t('compare')}
              >
                <ScaleIcon className="h-5 w-5 text-gray-600 dark:text-gray-400" />
              </button>
            </div>
          </div>
        </div>

        {/* Product info */}
        <div className="p-4">
          {/* Category */}
          <div className="text-xs text-gray-500 dark:text-gray-400 uppercase tracking-wide mb-1">
            {product.category}
          </div>

          {/* Product name */}
          <h3 className="font-medium text-gray-900 dark:text-white mb-2 line-clamp-2 group-hover:text-primary-600 dark:group-hover:text-primary-400 transition-colors">
            {product.name}
          </h3>

          {/* Rating */}
          {product.rating && (
            <div className="flex items-center space-x-1 mb-2">
              <div className="flex items-center">
                {[...Array(5)].map((_, i) => (
                  <StarIcon
                    key={i}
                    className={`h-4 w-4 ${
                      i < Math.floor(product.rating)
                        ? 'text-yellow-400 fill-current'
                        : 'text-gray-300 dark:text-gray-600'
                    }`}
                  />
                ))}
              </div>
              <span className="text-sm text-gray-600 dark:text-gray-400">
                ({product.reviewCount || 0})
              </span>
            </div>
          )}

          {/* Price */}
          <div className="flex items-center space-x-2 mb-3">
            <span className="text-lg font-bold text-gray-900 dark:text-white">
              ₹{product.price.toLocaleString()}
            </span>
            {product.originalPrice && product.originalPrice > product.price && (
              <span className="text-sm text-gray-500 dark:text-gray-400 line-through">
                ₹{product.originalPrice.toLocaleString()}
              </span>
            )}
          </div>

          {/* Stock status */}
          <div className="flex items-center justify-between mb-3">
            <span className={`text-xs font-medium ${stockStatus.color}`}>
              {stockStatus.text}
            </span>
            {product.stock > 0 && product.stock <= 10 && (
              <span className="text-xs text-gray-500 dark:text-gray-400">
                Only {product.stock} left
              </span>
            )}
          </div>
        </div>
      </Link>

      {/* Add to cart button */}
      <div className="px-4 pb-4">
        <button
          onClick={handleAddToCart}
          disabled={product.stock === 0}
          className={`w-full flex items-center justify-center space-x-2 py-2 px-4 rounded-lg transition-colors font-medium ${
            product.stock === 0
              ? 'bg-gray-200 dark:bg-gray-700 text-gray-400 dark:text-gray-500 cursor-not-allowed'
              : 'btn-primary'
          }`}
          aria-label={`${t('addToCart')} ${product.name}`}
        >
          <ShoppingCartIcon className="h-5 w-5" />
          <span>{product.stock === 0 ? t('outOfStock') : t('addToCart')}</span>
        </button>
      </div>
    </div>
  );
};

export default ProductCard;