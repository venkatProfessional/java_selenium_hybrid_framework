import i18n from 'i18next';
import { initReactI18next } from 'react-i18next';
import LanguageDetector from 'i18next-browser-languagedetector';

const resources = {
  en: {
    translation: {
      // Navigation
      home: 'Home',
      products: 'Products',
      cart: 'Cart',
      wishlist: 'Wishlist',
      orders: 'Orders',
      profile: 'Profile',
      login: 'Login',
      register: 'Register',
      logout: 'Logout',
      admin: 'Admin',
      
      // Common
      search: 'Search',
      filter: 'Filter',
      sort: 'Sort',
      category: 'Category',
      price: 'Price',
      addToCart: 'Add to Cart',
      addToWishlist: 'Add to Wishlist',
      buyNow: 'Buy Now',
      viewDetails: 'View Details',
      quickView: 'Quick View',
      compare: 'Compare',
      reviews: 'Reviews',
      rating: 'Rating',
      stock: 'Stock',
      inStock: 'In Stock',
      outOfStock: 'Out of Stock',
      lowStock: 'Low Stock',
      
      // Homepage
      heroTitle: 'Balaji Threads Shop: Quality Threads for Every Need',
      heroSubtitle: 'Discover premium quality threads, fabrics, and traditional wear',
      featuredProducts: 'Featured Products',
      shopNow: 'Shop Now',
      viewAll: 'View All',
      
      // Product categories
      sewingThreads: 'Sewing Threads',
      clothing: 'Clothing',
      bedsheets: 'Bedsheets',
      religiousItems: 'Religious Items',
      
      // Cart
      cartEmpty: 'Your cart is empty',
      continueShopping: 'Continue Shopping',
      removeFromCart: 'Remove from Cart',
      moveToWishlist: 'Move to Wishlist',
      quantity: 'Quantity',
      subtotal: 'Subtotal',
      total: 'Total',
      proceedToCheckout: 'Proceed to Checkout',
      
      // Checkout
      shippingAddress: 'Shipping Address',
      billingAddress: 'Billing Address',
      paymentMethod: 'Payment Method',
      orderSummary: 'Order Summary',
      placeOrder: 'Place Order',
      
      // User
      name: 'Name',
      email: 'Email',
      password: 'Password',
      confirmPassword: 'Confirm Password',
      phone: 'Phone',
      address: 'Address',
      city: 'City',
      state: 'State',
      pincode: 'Pincode',
      country: 'Country',
      
      // Admin
      dashboard: 'Dashboard',
      productManagement: 'Product Management',
      orderManagement: 'Order Management',
      userManagement: 'User Management',
      analytics: 'Analytics',
      notifications: 'Notifications',
      
      // Messages
      success: 'Success',
      error: 'Error',
      warning: 'Warning',
      info: 'Info',
      loading: 'Loading...',
      
      // Time
      today: 'Today',
      yesterday: 'Yesterday',
      thisWeek: 'This Week',
      thisMonth: 'This Month',
      
      // Actions
      save: 'Save',
      cancel: 'Cancel',
      delete: 'Delete',
      edit: 'Edit',
      update: 'Update',
      create: 'Create',
      submit: 'Submit',
      reset: 'Reset',
      clear: 'Clear',
      close: 'Close',
      back: 'Back',
      next: 'Next',
      previous: 'Previous',
      
      // Settings
      settings: 'Settings',
      darkMode: 'Dark Mode',
      lightMode: 'Light Mode',
      language: 'Language',
      english: 'English',
      hindi: 'हिन्दी'
    }
  },
  hi: {
    translation: {
      // Navigation
      home: 'होम',
      products: 'उत्पाद',
      cart: 'कार्ट',
      wishlist: 'विशलिस्ट',
      orders: 'ऑर्डर',
      profile: 'प्रोफाइल',
      login: 'लॉगिन',
      register: 'रजिस्टर',
      logout: 'लॉगआउट',
      admin: 'एडमिन',
      
      // Common
      search: 'खोजें',
      filter: 'फिल्टर',
      sort: 'सॉर्ट',
      category: 'श्रेणी',
      price: 'मूल्य',
      addToCart: 'कार्ट में डालें',
      addToWishlist: 'विशलिस्ट में डालें',
      buyNow: 'अभी खरीदें',
      viewDetails: 'विवरण देखें',
      quickView: 'त्वरित दृश्य',
      compare: 'तुलना',
      reviews: 'समीक्षा',
      rating: 'रेटिंग',
      stock: 'स्टॉक',
      inStock: 'स्टॉक में',
      outOfStock: 'स्टॉक खत्म',
      lowStock: 'कम स्टॉक',
      
      // Homepage
      heroTitle: 'बालाजी थ्रेड्स शॉप: हर जरूरत के लिए गुणवत्तापूर्ण धागे',
      heroSubtitle: 'प्रीमियम गुणवत्ता के धागे, कपड़े और पारंपरिक पोशाक खोजें',
      featuredProducts: 'फीचर्ड उत्पाद',
      shopNow: 'अभी खरीदारी करें',
      viewAll: 'सभी देखें',
      
      // Product categories
      sewingThreads: 'सिलाई के धागे',
      clothing: 'कपड़े',
      bedsheets: 'बेडशीट',
      religiousItems: 'धार्मिक वस्तुएं',
      
      // Cart
      cartEmpty: 'आपका कार्ट खाली है',
      continueShopping: 'खरीदारी जारी रखें',
      removeFromCart: 'कार्ट से हटाएं',
      moveToWishlist: 'विशलिस्ट में भेजें',
      quantity: 'मात्रा',
      subtotal: 'उप-योग',
      total: 'कुल',
      proceedToCheckout: 'चेकआउट पर जाएं',
      
      // Checkout
      shippingAddress: 'शिपिंग पता',
      billingAddress: 'बिलिंग पता',
      paymentMethod: 'भुगतान विधि',
      orderSummary: 'ऑर्डर सारांश',
      placeOrder: 'ऑर्डर दें',
      
      // User
      name: 'नाम',
      email: 'ईमेल',
      password: 'पासवर्ड',
      confirmPassword: 'पासवर्ड की पुष्टि करें',
      phone: 'फोन',
      address: 'पता',
      city: 'शहर',
      state: 'राज्य',
      pincode: 'पिनकोड',
      country: 'देश',
      
      // Admin
      dashboard: 'डैशबोर्ड',
      productManagement: 'उत्पाद प्रबंधन',
      orderManagement: 'ऑर्डर प्रबंधन',
      userManagement: 'उपयोगकर्ता प्रबंधन',
      analytics: 'एनालिटिक्स',
      notifications: 'सूचनाएं',
      
      // Messages
      success: 'सफलता',
      error: 'त्रुटि',
      warning: 'चेतावनी',
      info: 'जानकारी',
      loading: 'लोड हो रहा है...',
      
      // Time
      today: 'आज',
      yesterday: 'कल',
      thisWeek: 'इस सप्ताह',
      thisMonth: 'इस महीने',
      
      // Actions
      save: 'सेव',
      cancel: 'रद्द',
      delete: 'डिलीट',
      edit: 'एडिट',
      update: 'अपडेट',
      create: 'बनाएं',
      submit: 'सबमिट',
      reset: 'रीसेट',
      clear: 'क्लियर',
      close: 'बंद',
      back: 'वापस',
      next: 'अगला',
      previous: 'पिछला',
      
      // Settings
      settings: 'सेटिंग्स',
      darkMode: 'डार्क मोड',
      lightMode: 'लाइट मोड',
      language: 'भाषा',
      english: 'English',
      hindi: 'हिन्दी'
    }
  }
};

i18n
  .use(LanguageDetector)
  .use(initReactI18next)
  .init({
    resources,
    fallbackLng: 'en',
    debug: false,
    interpolation: {
      escapeValue: false,
    },
    detection: {
      order: ['localStorage', 'navigator', 'htmlTag'],
      caches: ['localStorage'],
    }
  });

export default i18n;