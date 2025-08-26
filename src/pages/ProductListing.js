import React from 'react';
import { useApp } from '../contexts/AppContext';
import ProductCard from '../components/common/ProductCard';

const ProductListing = () => {
  const { state } = useApp();

  return (
    <div className="min-h-screen py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <h1 className="text-3xl font-bold text-gray-900 dark:text-white mb-8">
          All Products
        </h1>
        
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
          {state.products.map((product) => (
            <ProductCard key={product.id} product={product} />
          ))}
        </div>
        
        {state.products.length === 0 && (
          <div className="text-center py-12">
            <p className="text-gray-500 dark:text-gray-400">
              No products available.
            </p>
          </div>
        )}
      </div>
    </div>
  );
};

export default ProductListing;