import React, { useEffect } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { AppProvider, useApp } from './contexts/AppContext';
import './i18n';

// Layout components
import Header from './components/layout/Header';
import Footer from './components/layout/Footer';
import Notifications from './components/common/Notifications';

// Public pages
import Home from './pages/Home';
import ProductListing from './pages/ProductListing';
import ProductDetail from './pages/ProductDetail';
import Cart from './pages/Cart';
import Checkout from './pages/Checkout';
import Wishlist from './pages/Wishlist';
import Orders from './pages/Orders';
import Profile from './pages/Profile';
import Compare from './pages/Compare';
import Login from './pages/auth/Login';
import Register from './pages/auth/Register';

// Admin pages
import AdminLogin from './pages/admin/AdminLogin';
import AdminDashboard from './pages/admin/AdminDashboard';
import AdminProducts from './pages/admin/AdminProducts';
import AdminOrders from './pages/admin/AdminOrders';
import AdminUsers from './pages/admin/AdminUsers';
import AdminPromos from './pages/admin/AdminPromos';
import AdminAnalytics from './pages/admin/AdminAnalytics';

// Protected route wrapper
const ProtectedRoute = ({ children, requireAuth = false, requireAdmin = false }) => {
  const { state } = useApp();
  
  if (requireAuth && !state.isAuthenticated) {
    return <Navigate to="/login" replace />;
  }
  
  if (requireAdmin && (!state.user || state.user.role !== 'admin')) {
    return <Navigate to="/admin/login" replace />;
  }
  
  return children;
};

// Theme wrapper component
const ThemeWrapper = ({ children }) => {
  const { state, actions } = useApp();
  const { i18n } = useTranslation();
  
  useEffect(() => {
    // Apply theme
    const root = document.documentElement;
    if (state.theme === 'dark') {
      root.classList.add('dark');
    } else {
      root.classList.remove('dark');
    }
  }, [state.theme]);
  
  useEffect(() => {
    // Apply language
    i18n.changeLanguage(state.language);
    const root = document.documentElement;
    root.setAttribute('lang', state.language);
    if (state.language === 'hi') {
      root.classList.add('font-hindi');
    } else {
      root.classList.remove('font-hindi');
    }
  }, [state.language, i18n]);
  
  return (
    <div className="min-h-screen bg-white dark:bg-gray-900 transition-colors duration-300">
      {children}
    </div>
  );
};

// Main App component
const AppContent = () => {
  return (
    <Router>
      <ThemeWrapper>
        <div className="flex flex-col min-h-screen">
          <Header />
          <main className="flex-1">
            <Routes>
              {/* Public Routes */}
              <Route path="/" element={<Home />} />
              <Route path="/products" element={<ProductListing />} />
              <Route path="/products/:id" element={<ProductDetail />} />
              <Route path="/cart" element={<Cart />} />
              <Route path="/wishlist" element={<Wishlist />} />
              <Route path="/compare" element={<Compare />} />
              <Route path="/login" element={<Login />} />
              <Route path="/register" element={<Register />} />
              
              {/* Protected User Routes */}
              <Route 
                path="/checkout" 
                element={
                  <ProtectedRoute requireAuth={true}>
                    <Checkout />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/orders" 
                element={
                  <ProtectedRoute requireAuth={true}>
                    <Orders />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/profile" 
                element={
                  <ProtectedRoute requireAuth={true}>
                    <Profile />
                  </ProtectedRoute>
                } 
              />
              
              {/* Admin Routes */}
              <Route path="/admin/login" element={<AdminLogin />} />
              <Route 
                path="/admin/dashboard" 
                element={
                  <ProtectedRoute requireAdmin={true}>
                    <AdminDashboard />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/admin/products" 
                element={
                  <ProtectedRoute requireAdmin={true}>
                    <AdminProducts />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/admin/orders" 
                element={
                  <ProtectedRoute requireAdmin={true}>
                    <AdminOrders />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/admin/users" 
                element={
                  <ProtectedRoute requireAdmin={true}>
                    <AdminUsers />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/admin/promos" 
                element={
                  <ProtectedRoute requireAdmin={true}>
                    <AdminPromos />
                  </ProtectedRoute>
                } 
              />
              <Route 
                path="/admin/analytics" 
                element={
                  <ProtectedRoute requireAdmin={true}>
                    <AdminAnalytics />
                  </ProtectedRoute>
                } 
              />
              
              {/* Redirect admin to dashboard */}
              <Route path="/admin" element={<Navigate to="/admin/dashboard" replace />} />
              
              {/* 404 fallback */}
              <Route path="*" element={<Navigate to="/" replace />} />
            </Routes>
          </main>
          <Footer />
        </div>
        <Notifications />
      </ThemeWrapper>
    </Router>
  );
};

// Root App component with providers
function App() {
  return (
    <AppProvider>
      <AppContent />
    </AppProvider>
  );
}

export default App;