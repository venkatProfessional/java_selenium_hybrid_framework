import React from 'react';

const AdminLogin = () => {
  return (
    <div className="min-h-screen flex items-center justify-center py-12 px-4 sm:px-6 lg:px-8">
      <div className="max-w-md w-full space-y-8">
        <div>
          <h2 className="mt-6 text-center text-3xl font-bold text-gray-900 dark:text-white">
            Admin Login
          </h2>
          <p className="mt-2 text-center text-sm text-gray-600 dark:text-gray-400">
            Username: admin | Password: admin
          </p>
        </div>
        <div className="text-center py-12">
          <p className="text-gray-500 dark:text-gray-400">
            Admin login functionality will be implemented here
          </p>
        </div>
      </div>
    </div>
  );
};

export default AdminLogin;