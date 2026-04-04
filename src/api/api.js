import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:7010",  // Your backend URL
  headers: {
    "Content-Type": "application/json",
  },
});

// Add token to every request
API.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token");
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

export default API;