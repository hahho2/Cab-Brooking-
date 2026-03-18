import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

const api = axios.create({
    baseURL: API_URL,
});

api.interceptors.request.use((config) => {
    const token = localStorage.getItem('token');
    const isAuthEndpoint = config.url?.startsWith('/auth/login') || config.url?.startsWith('/auth/register');
    if (token && !isAuthEndpoint) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

export const authService = {
    login: (credentials) => api.post('/auth/login', credentials),
    register: (userData) => api.post('/auth/register', userData),
};

export const rideService = {
    bookRide: (rideData) => api.post('/rides/book', rideData),
    acceptRide: (rideId) => api.put(`/rides/accept/${rideId}`),
};

export default api;
