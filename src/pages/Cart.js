import React from 'react';
import { useTranslation } from 'react-i18next';
import { useApp } from '../contexts/AppContext';

const Cart = () => {
  const { t } = useTranslation();
  const { state } = useApp();

  if (state.cart.length === 0) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="text-center">
          <h1 className="text-2xl font-bold text-gray-900 dark:text-white mb-4">
            {t('cartEmpty')}
          </h1>
          <p className="text-gray-600 dark:text-gray-400 mb-8">
            Add some products to get started
          </p>
          <a href="/products" className="btn-primary">
            {t('continueShopping')}
          </a>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <h1 className="text-3xl font-bold text-gray-900 dark:text-white mb-8">
          {t('cart')}
        </h1>
        
        <div className="text-center py-12">
          <p className="text-gray-500 dark:text-gray-400">
            Cart functionality will be implemented here
          </p>
        </div>
      </div>
    </div>
  );
};

export default Cart;