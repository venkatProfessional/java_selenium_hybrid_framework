import React, { createContext, useContext, useReducer, useEffect } from 'react';
import { v4 as uuidv4 } from 'uuid';

// Initial state
const initialState = {
  // User state
  user: null,
  users: [],
  isAuthenticated: false,
  
  // Product state
  products: [],
  categories: ['Sewing Threads', 'Clothing', 'Bedsheets', 'Religious Items'],
  
  // Cart state
  cart: [],
  
  // Wishlist state
  wishlist: [],
  
  // Orders state
  orders: [],
  
  // Reviews state
  reviews: [],
  
  // Recently viewed products
  recentlyViewed: [],
  
  // Compare products
  compareProducts: [],
  
  // Notifications
  notifications: [],
  
  // Audit log for admin actions
  auditLog: [],
  
  // Promo codes
  promoCodes: [
    {
      id: 'THREAD10',
      code: 'THREAD10',
      discount: 10,
      type: 'percentage',
      minOrderValue: 500,
      expiryDate: '2024-12-31',
      isActive: true
    },
    {
      id: 'WELCOME20',
      code: 'WELCOME20',
      discount: 20,
      type: 'percentage',
      minOrderValue: 1000,
      expiryDate: '2024-12-31',
      isActive: true
    }
  ],
  
  // App settings
  theme: 'light',
  language: 'en',
  
  // Loading states
  loading: {
    products: false,
    orders: false,
    user: false
  }
};

// Action types
const ActionTypes = {
  // User actions
  SET_USER: 'SET_USER',
  LOGIN_USER: 'LOGIN_USER',
  LOGOUT_USER: 'LOGOUT_USER',
  REGISTER_USER: 'REGISTER_USER',
  UPDATE_USER: 'UPDATE_USER',
  SET_USERS: 'SET_USERS',
  
  // Product actions
  SET_PRODUCTS: 'SET_PRODUCTS',
  ADD_PRODUCT: 'ADD_PRODUCT',
  UPDATE_PRODUCT: 'UPDATE_PRODUCT',
  DELETE_PRODUCT: 'DELETE_PRODUCT',
  
  // Cart actions
  ADD_TO_CART: 'ADD_TO_CART',
  REMOVE_FROM_CART: 'REMOVE_FROM_CART',
  UPDATE_CART_QUANTITY: 'UPDATE_CART_QUANTITY',
  CLEAR_CART: 'CLEAR_CART',
  MOVE_TO_WISHLIST: 'MOVE_TO_WISHLIST',
  
  // Wishlist actions
  ADD_TO_WISHLIST: 'ADD_TO_WISHLIST',
  REMOVE_FROM_WISHLIST: 'REMOVE_FROM_WISHLIST',
  MOVE_TO_CART: 'MOVE_TO_CART',
  
  // Order actions
  CREATE_ORDER: 'CREATE_ORDER',
  UPDATE_ORDER_STATUS: 'UPDATE_ORDER_STATUS',
  SET_ORDERS: 'SET_ORDERS',
  
  // Review actions
  ADD_REVIEW: 'ADD_REVIEW',
  SET_REVIEWS: 'SET_REVIEWS',
  
  // Recently viewed
  ADD_TO_RECENTLY_VIEWED: 'ADD_TO_RECENTLY_VIEWED',
  
  // Compare products
  ADD_TO_COMPARE: 'ADD_TO_COMPARE',
  REMOVE_FROM_COMPARE: 'REMOVE_FROM_COMPARE',
  CLEAR_COMPARE: 'CLEAR_COMPARE',
  
  // Notifications
  ADD_NOTIFICATION: 'ADD_NOTIFICATION',
  REMOVE_NOTIFICATION: 'REMOVE_NOTIFICATION',
  CLEAR_NOTIFICATIONS: 'CLEAR_NOTIFICATIONS',
  
  // Audit log
  ADD_AUDIT_LOG: 'ADD_AUDIT_LOG',
  
  // Promo codes
  ADD_PROMO_CODE: 'ADD_PROMO_CODE',
  UPDATE_PROMO_CODE: 'UPDATE_PROMO_CODE',
  DELETE_PROMO_CODE: 'DELETE_PROMO_CODE',
  
  // App settings
  SET_THEME: 'SET_THEME',
  SET_LANGUAGE: 'SET_LANGUAGE',
  
  // Loading states
  SET_LOADING: 'SET_LOADING',
  
  // Data management
  IMPORT_DATA: 'IMPORT_DATA',
  RESET_DATA: 'RESET_DATA'
};

// Reducer
const appReducer = (state, action) => {
  switch (action.type) {
    case ActionTypes.SET_USER:
      return { ...state, user: action.payload };
      
    case ActionTypes.LOGIN_USER:
      return {
        ...state,
        user: action.payload,
        isAuthenticated: true
      };
      
    case ActionTypes.LOGOUT_USER:
      return {
        ...state,
        user: null,
        isAuthenticated: false,
        cart: [],
        wishlist: [],
        compareProducts: []
      };
      
    case ActionTypes.REGISTER_USER:
      return {
        ...state,
        users: [...state.users, action.payload],
        user: action.payload,
        isAuthenticated: true
      };
      
    case ActionTypes.UPDATE_USER:
      return {
        ...state,
        user: { ...state.user, ...action.payload },
        users: state.users.map(user => 
          user.id === action.payload.id 
            ? { ...user, ...action.payload }
            : user
        )
      };
      
    case ActionTypes.SET_USERS:
      return { ...state, users: action.payload };
      
    case ActionTypes.SET_PRODUCTS:
      return { ...state, products: action.payload };
      
    case ActionTypes.ADD_PRODUCT:
      return {
        ...state,
        products: [...state.products, action.payload]
      };
      
    case ActionTypes.UPDATE_PRODUCT:
      return {
        ...state,
        products: state.products.map(product =>
          product.id === action.payload.id
            ? { ...product, ...action.payload }
            : product
        )
      };
      
    case ActionTypes.DELETE_PRODUCT:
      return {
        ...state,
        products: state.products.filter(product => product.id !== action.payload)
      };
      
    case ActionTypes.ADD_TO_CART:
      const existingCartItem = state.cart.find(item => 
        item.productId === action.payload.productId && 
        JSON.stringify(item.variants) === JSON.stringify(action.payload.variants)
      );
      
      if (existingCartItem) {
        return {
          ...state,
          cart: state.cart.map(item =>
            item.id === existingCartItem.id
              ? { ...item, quantity: item.quantity + action.payload.quantity }
              : item
          )
        };
      }
      
      return {
        ...state,
        cart: [...state.cart, { ...action.payload, id: uuidv4() }]
      };
      
    case ActionTypes.REMOVE_FROM_CART:
      return {
        ...state,
        cart: state.cart.filter(item => item.id !== action.payload)
      };
      
    case ActionTypes.UPDATE_CART_QUANTITY:
      return {
        ...state,
        cart: state.cart.map(item =>
          item.id === action.payload.id
            ? { ...item, quantity: action.payload.quantity }
            : item
        )
      };
      
    case ActionTypes.CLEAR_CART:
      return { ...state, cart: [] };
      
    case ActionTypes.MOVE_TO_WISHLIST:
      const cartItem = state.cart.find(item => item.id === action.payload);
      if (!cartItem) return state;
      
      const wishlistItem = {
        id: uuidv4(),
        productId: cartItem.productId,
        variants: cartItem.variants,
        addedAt: new Date().toISOString()
      };
      
      return {
        ...state,
        cart: state.cart.filter(item => item.id !== action.payload),
        wishlist: [...state.wishlist, wishlistItem]
      };
      
    case ActionTypes.ADD_TO_WISHLIST:
      const existingWishlistItem = state.wishlist.find(item => 
        item.productId === action.payload.productId
      );
      
      if (existingWishlistItem) return state;
      
      return {
        ...state,
        wishlist: [...state.wishlist, { ...action.payload, id: uuidv4() }]
      };
      
    case ActionTypes.REMOVE_FROM_WISHLIST:
      return {
        ...state,
        wishlist: state.wishlist.filter(item => item.id !== action.payload)
      };
      
    case ActionTypes.MOVE_TO_CART:
      const wishItem = state.wishlist.find(item => item.id === action.payload);
      if (!wishItem) return state;
      
      const cartItemFromWish = {
        id: uuidv4(),
        productId: wishItem.productId,
        variants: wishItem.variants,
        quantity: 1,
        addedAt: new Date().toISOString()
      };
      
      return {
        ...state,
        wishlist: state.wishlist.filter(item => item.id !== action.payload),
        cart: [...state.cart, cartItemFromWish]
      };
      
    case ActionTypes.CREATE_ORDER:
      return {
        ...state,
        orders: [...state.orders, action.payload],
        cart: []
      };
      
    case ActionTypes.UPDATE_ORDER_STATUS:
      return {
        ...state,
        orders: state.orders.map(order =>
          order.id === action.payload.orderId
            ? { ...order, status: action.payload.status, updatedAt: new Date().toISOString() }
            : order
        )
      };
      
    case ActionTypes.SET_ORDERS:
      return { ...state, orders: action.payload };
      
    case ActionTypes.ADD_REVIEW:
      return {
        ...state,
        reviews: [...state.reviews, action.payload]
      };
      
    case ActionTypes.SET_REVIEWS:
      return { ...state, reviews: action.payload };
      
    case ActionTypes.ADD_TO_RECENTLY_VIEWED:
      const filteredRecent = state.recentlyViewed.filter(id => id !== action.payload);
      return {
        ...state,
        recentlyViewed: [action.payload, ...filteredRecent].slice(0, 10)
      };
      
    case ActionTypes.ADD_TO_COMPARE:
      if (state.compareProducts.length >= 4 || state.compareProducts.includes(action.payload)) {
        return state;
      }
      return {
        ...state,
        compareProducts: [...state.compareProducts, action.payload]
      };
      
    case ActionTypes.REMOVE_FROM_COMPARE:
      return {
        ...state,
        compareProducts: state.compareProducts.filter(id => id !== action.payload)
      };
      
    case ActionTypes.CLEAR_COMPARE:
      return { ...state, compareProducts: [] };
      
    case ActionTypes.ADD_NOTIFICATION:
      return {
        ...state,
        notifications: [...state.notifications, { ...action.payload, id: uuidv4() }]
      };
      
    case ActionTypes.REMOVE_NOTIFICATION:
      return {
        ...state,
        notifications: state.notifications.filter(notif => notif.id !== action.payload)
      };
      
    case ActionTypes.CLEAR_NOTIFICATIONS:
      return { ...state, notifications: [] };
      
    case ActionTypes.ADD_AUDIT_LOG:
      return {
        ...state,
        auditLog: [...state.auditLog, { ...action.payload, id: uuidv4(), timestamp: new Date().toISOString() }]
      };
      
    case ActionTypes.ADD_PROMO_CODE:
      return {
        ...state,
        promoCodes: [...state.promoCodes, action.payload]
      };
      
    case ActionTypes.UPDATE_PROMO_CODE:
      return {
        ...state,
        promoCodes: state.promoCodes.map(code =>
          code.id === action.payload.id
            ? { ...code, ...action.payload }
            : code
        )
      };
      
    case ActionTypes.DELETE_PROMO_CODE:
      return {
        ...state,
        promoCodes: state.promoCodes.filter(code => code.id !== action.payload)
      };
      
    case ActionTypes.SET_THEME:
      return { ...state, theme: action.payload };
      
    case ActionTypes.SET_LANGUAGE:
      return { ...state, language: action.payload };
      
    case ActionTypes.SET_LOADING:
      return {
        ...state,
        loading: { ...state.loading, ...action.payload }
      };
      
    case ActionTypes.IMPORT_DATA:
      return { ...state, ...action.payload };
      
    case ActionTypes.RESET_DATA:
      return { ...initialState, theme: state.theme, language: state.language };
      
    default:
      return state;
  }
};

// Create context
const AppContext = createContext();

// Provider component
export const AppProvider = ({ children }) => {
  const [state, dispatch] = useReducer(appReducer, initialState);

  // Load data from localStorage on mount
  useEffect(() => {
    const loadStoredData = () => {
      try {
        const storedData = localStorage.getItem('balajiThreadsData');
        if (storedData) {
          const data = JSON.parse(storedData);
          dispatch({ type: ActionTypes.IMPORT_DATA, payload: data });
        } else {
          // Initialize with seed data if no stored data
          initializeSeedData();
        }
      } catch (error) {
        console.error('Error loading stored data:', error);
        initializeSeedData();
      }
    };

    loadStoredData();
  }, []);

  // Save data to localStorage whenever state changes
  useEffect(() => {
    try {
      localStorage.setItem('balajiThreadsData', JSON.stringify(state));
    } catch (error) {
      console.error('Error saving data to localStorage:', error);
    }
  }, [state]);

  // Initialize seed data
  const initializeSeedData = () => {
    const seedData = getSeedData();
    dispatch({ type: ActionTypes.IMPORT_DATA, payload: seedData });
  };

  // Action creators
  const actions = {
    // User actions
    setUser: (user) => dispatch({ type: ActionTypes.SET_USER, payload: user }),
    loginUser: (user) => dispatch({ type: ActionTypes.LOGIN_USER, payload: user }),
    logoutUser: () => dispatch({ type: ActionTypes.LOGOUT_USER }),
    registerUser: (user) => dispatch({ type: ActionTypes.REGISTER_USER, payload: user }),
    updateUser: (userData) => dispatch({ type: ActionTypes.UPDATE_USER, payload: userData }),
    setUsers: (users) => dispatch({ type: ActionTypes.SET_USERS, payload: users }),

    // Product actions
    setProducts: (products) => dispatch({ type: ActionTypes.SET_PRODUCTS, payload: products }),
    addProduct: (product) => dispatch({ type: ActionTypes.ADD_PRODUCT, payload: product }),
    updateProduct: (product) => dispatch({ type: ActionTypes.UPDATE_PRODUCT, payload: product }),
    deleteProduct: (productId) => dispatch({ type: ActionTypes.DELETE_PRODUCT, payload: productId }),

    // Cart actions
    addToCart: (item) => dispatch({ type: ActionTypes.ADD_TO_CART, payload: item }),
    removeFromCart: (itemId) => dispatch({ type: ActionTypes.REMOVE_FROM_CART, payload: itemId }),
    updateCartQuantity: (itemId, quantity) => dispatch({ 
      type: ActionTypes.UPDATE_CART_QUANTITY, 
      payload: { id: itemId, quantity } 
    }),
    clearCart: () => dispatch({ type: ActionTypes.CLEAR_CART }),
    moveToWishlist: (itemId) => dispatch({ type: ActionTypes.MOVE_TO_WISHLIST, payload: itemId }),

    // Wishlist actions
    addToWishlist: (item) => dispatch({ type: ActionTypes.ADD_TO_WISHLIST, payload: item }),
    removeFromWishlist: (itemId) => dispatch({ type: ActionTypes.REMOVE_FROM_WISHLIST, payload: itemId }),
    moveToCart: (itemId) => dispatch({ type: ActionTypes.MOVE_TO_CART, payload: itemId }),

    // Order actions
    createOrder: (order) => dispatch({ type: ActionTypes.CREATE_ORDER, payload: order }),
    updateOrderStatus: (orderId, status) => dispatch({ 
      type: ActionTypes.UPDATE_ORDER_STATUS, 
      payload: { orderId, status } 
    }),
    setOrders: (orders) => dispatch({ type: ActionTypes.SET_ORDERS, payload: orders }),

    // Review actions
    addReview: (review) => dispatch({ type: ActionTypes.ADD_REVIEW, payload: review }),
    setReviews: (reviews) => dispatch({ type: ActionTypes.SET_REVIEWS, payload: reviews }),

    // Recently viewed
    addToRecentlyViewed: (productId) => dispatch({ 
      type: ActionTypes.ADD_TO_RECENTLY_VIEWED, 
      payload: productId 
    }),

    // Compare products
    addToCompare: (productId) => dispatch({ type: ActionTypes.ADD_TO_COMPARE, payload: productId }),
    removeFromCompare: (productId) => dispatch({ type: ActionTypes.REMOVE_FROM_COMPARE, payload: productId }),
    clearCompare: () => dispatch({ type: ActionTypes.CLEAR_COMPARE }),

    // Notifications
    addNotification: (notification) => dispatch({ type: ActionTypes.ADD_NOTIFICATION, payload: notification }),
    removeNotification: (notificationId) => dispatch({ 
      type: ActionTypes.REMOVE_NOTIFICATION, 
      payload: notificationId 
    }),
    clearNotifications: () => dispatch({ type: ActionTypes.CLEAR_NOTIFICATIONS }),

    // Audit log
    addAuditLog: (log) => dispatch({ type: ActionTypes.ADD_AUDIT_LOG, payload: log }),

    // Promo codes
    addPromoCode: (code) => dispatch({ type: ActionTypes.ADD_PROMO_CODE, payload: code }),
    updatePromoCode: (code) => dispatch({ type: ActionTypes.UPDATE_PROMO_CODE, payload: code }),
    deletePromoCode: (codeId) => dispatch({ type: ActionTypes.DELETE_PROMO_CODE, payload: codeId }),

    // App settings
    setTheme: (theme) => dispatch({ type: ActionTypes.SET_THEME, payload: theme }),
    setLanguage: (language) => dispatch({ type: ActionTypes.SET_LANGUAGE, payload: language }),

    // Loading states
    setLoading: (loadingState) => dispatch({ type: ActionTypes.SET_LOADING, payload: loadingState }),

    // Data management
    importData: (data) => dispatch({ type: ActionTypes.IMPORT_DATA, payload: data }),
    resetData: () => dispatch({ type: ActionTypes.RESET_DATA })
  };

  return (
    <AppContext.Provider value={{ state, actions }}>
      {children}
    </AppContext.Provider>
  );
};

// Hook to use context
export const useApp = () => {
  const context = useContext(AppContext);
  if (!context) {
    throw new Error('useApp must be used within an AppProvider');
  }
  return context;
};

// Seed data function
const getSeedData = () => ({
  ...initialState,
  products: [
    {
      id: '1',
      name: 'Premium Cotton Sewing Thread Set',
      description: 'High-quality cotton threads in assorted colors. Perfect for all your sewing needs.',
      price: 299,
      originalPrice: 399,
      category: 'Sewing Threads',
      image: 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=500',
      images: [
        'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=500',
        'https://images.unsplash.com/photo-1556905055-8f358a7a47b2?w=500'
      ],
      stock: 50,
      variants: {
        colors: ['Red', 'Blue', 'Green', 'Yellow', 'Black', 'White'],
        sizes: ['50m', '100m', '200m']
      },
      tags: ['cotton', 'sewing', 'thread', 'assorted', 'premium'],
      rating: 4.5,
      reviewCount: 23,
      featured: true,
      createdAt: '2024-01-01T00:00:00Z'
    },
    {
      id: '2',
      name: 'Traditional Cotton Kurta',
      description: 'Comfortable cotton kurta with traditional Indian design. Perfect for daily wear.',
      price: 899,
      originalPrice: 1299,
      category: 'Clothing',
      image: 'https://images.unsplash.com/photo-1583743089695-4b816a340f82?w=500',
      images: [
        'https://images.unsplash.com/photo-1583743089695-4b816a340f82?w=500',
        'https://images.unsplash.com/photo-1583743089695-4b816a340f82?w=500'
      ],
      stock: 25,
      variants: {
        colors: ['White', 'Cream', 'Light Blue'],
        sizes: ['S', 'M', 'L', 'XL', 'XXL']
      },
      tags: ['kurta', 'cotton', 'traditional', 'indian', 'clothing'],
      rating: 4.3,
      reviewCount: 18,
      featured: true,
      createdAt: '2024-01-02T00:00:00Z'
    },
    {
      id: '3',
      name: 'Luxury Cotton Bedsheet Set',
      description: 'Premium quality cotton bedsheet set with pillow covers. Soft and comfortable.',
      price: 1599,
      originalPrice: 2199,
      category: 'Bedsheets',
      image: 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=500',
      images: [
        'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=500',
        'https://images.unsplash.com/photo-1586023492125-27b2c045efd7?w=500'
      ],
      stock: 15,
      variants: {
        colors: ['White', 'Blue', 'Pink', 'Green'],
        sizes: ['Single', 'Double', 'Queen', 'King']
      },
      tags: ['bedsheet', 'cotton', 'luxury', 'comfortable', 'set'],
      rating: 4.7,
      reviewCount: 31,
      featured: true,
      createdAt: '2024-01-03T00:00:00Z'
    },
    {
      id: '4',
      name: 'Sacred Thread (Janeu)',
      description: 'Traditional sacred thread for religious ceremonies. Made with pure cotton.',
      price: 99,
      originalPrice: 149,
      category: 'Religious Items',
      image: 'https://images.unsplash.com/photo-1578662996442-48f60103fc96?w=500',
      images: [
        'https://images.unsplash.com/photo-1578662996442-48f60103fc96?w=500'
      ],
      stock: 100,
      variants: {
        sizes: ['Standard']
      },
      tags: ['janeu', 'sacred', 'thread', 'religious', 'cotton'],
      rating: 4.8,
      reviewCount: 45,
      featured: false,
      createdAt: '2024-01-04T00:00:00Z'
    },
    {
      id: '5',
      name: 'Silk Embroidery Thread Collection',
      description: 'Beautiful silk threads for embroidery work. Available in vibrant colors.',
      price: 499,
      originalPrice: 699,
      category: 'Sewing Threads',
      image: 'https://images.unsplash.com/photo-1558618047-3c8c76ca7d13?w=500',
      images: [
        'https://images.unsplash.com/photo-1558618047-3c8c76ca7d13?w=500',
        'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=500'
      ],
      stock: 30,
      variants: {
        colors: ['Gold', 'Silver', 'Red', 'Blue', 'Green', 'Purple'],
        sizes: ['25m', '50m']
      },
      tags: ['silk', 'embroidery', 'thread', 'vibrant', 'collection'],
      rating: 4.6,
      reviewCount: 27,
      featured: true,
      createdAt: '2024-01-05T00:00:00Z'
    },
    {
      id: '6',
      name: 'Designer Saree Blouse',
      description: 'Elegant designer blouse perfect for sarees. Available in multiple designs.',
      price: 1299,
      originalPrice: 1899,
      category: 'Clothing',
      image: 'https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?w=500',
      images: [
        'https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?w=500'
      ],
      stock: 20,
      variants: {
        colors: ['Gold', 'Red', 'Blue', 'Green'],
        sizes: ['32', '34', '36', '38', '40', '42']
      },
      tags: ['blouse', 'saree', 'designer', 'elegant', 'traditional'],
      rating: 4.4,
      reviewCount: 19,
      featured: true,
      createdAt: '2024-01-06T00:00:00Z'
    }
  ],
  users: [
    {
      id: 'admin',
      name: 'Admin User',
      email: 'admin@balajithread.com',
      password: 'admin', // In real app, this would be hashed
      role: 'admin',
      phone: '+91-9876543210',
      address: {
        street: '123 Admin Street',
        city: 'Mumbai',
        state: 'Maharashtra',
        pincode: '400001',
        country: 'India'
      },
      createdAt: '2024-01-01T00:00:00Z'
    }
  ],
  reviews: [
    {
      id: '1',
      productId: '1',
      userId: 'user1',
      userName: 'Priya Sharma',
      rating: 5,
      comment: 'Excellent quality threads! Very satisfied with the purchase.',
      createdAt: '2024-01-15T10:30:00Z'
    },
    {
      id: '2',
      productId: '1',
      userId: 'user2',
      userName: 'Raj Kumar',
      rating: 4,
      comment: 'Good quality, fast delivery. Recommended!',
      createdAt: '2024-01-20T14:45:00Z'
    },
    {
      id: '3',
      productId: '2',
      userId: 'user3',
      userName: 'Anita Patel',
      rating: 4,
      comment: 'Comfortable kurta, good fabric quality.',
      createdAt: '2024-01-18T09:15:00Z'
    }
  ]
});

export default AppContext;