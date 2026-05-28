import React, { useEffect, useState } from "react";
import axios from "axios";
import "./App.css";

const API_URL = "http://localhost:8080/api/v1/books";

function App() {
  const [books, setBooks] = useState([]);
  const [formData, setFormData] = useState({
    bookName: "",
    bookAuthor: "",
    bookISBN: "",
    bookPublisher: "",
    bookDescription: "",
    bookCategory: "",
    bookStatus: "Available",
  });

  useEffect(() => {
    fetchBooks();
  }, []);

  const fetchBooks = async () => {
    try {
      const response = await axios.get(API_URL);
      setBooks(response.data);
    } catch (error) {
      console.error("Error fetching books:", error);
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await axios.post(API_URL, formData);

      setFormData({
        bookName: "",
        bookAuthor: "",
        bookISBN: "",
        bookPublisher: "",
        bookDescription: "",
        bookCategory: "",
        bookStatus: "Available",
      });

      fetchBooks();
    } catch (error) {
      console.error("Error adding book:", error);
    }
  };

  const deleteBook = async (id) => {
    try {
      await axios.delete(`${API_URL}/id/${id}`);
      fetchBooks();
    } catch (error) {
      console.error("Error deleting book:", error);
    }
  };

  return (
    <div className="app-container">
      <header className="header">
        <h1>Library Management System</h1>
        <p>Manage your books easily with React + Spring Boot</p>
      </header>

      <div className="content-grid">
        <div className="form-card">
          <h2>Add New Book</h2>

          <form onSubmit={handleSubmit}>
            <input
              type="text"
              name="bookName"
              placeholder="Book Name"
              value={formData.bookName}
              onChange={handleChange}
              required
            />

            <input
              type="text"
              name="bookAuthor"
              placeholder="Author"
              value={formData.bookAuthor}
              onChange={handleChange}
              required
            />

            <input
              type="text"
              name="bookISBN"
              placeholder="ISBN"
              value={formData.bookISBN}
              onChange={handleChange}
            />

            <input
              type="text"
              name="bookPublisher"
              placeholder="Publisher"
              value={formData.bookPublisher}
              onChange={handleChange}
            />

            <input
              type="text"
              name="bookCategory"
              placeholder="Category"
              value={formData.bookCategory}
              onChange={handleChange}
            />

            <textarea
              name="bookDescription"
              placeholder="Book Description"
              value={formData.bookDescription}
              onChange={handleChange}
            ></textarea>

            <select
              name="bookStatus"
              value={formData.bookStatus}
              onChange={handleChange}
            >
              <option value="Available">Available</option>
              <option value="Borrowed">Borrowed</option>
              <option value="Reserved">Reserved</option>
            </select>

            <button type="submit">Add Book</button>
          </form>
        </div>

        <div className="books-card">
          <h2>Book Collection</h2>

          <div className="books-grid">
            {books.length > 0 ? (
              books.map((book) => (
                <div key={book.id} className="book-item">
                  <h3>{book.bookName}</h3>
                  <p><strong>Author:</strong> {book.bookAuthor}</p>
                  <p><strong>ISBN:</strong> {book.bookISBN}</p>
                  <p><strong>Publisher:</strong> {book.bookPublisher}</p>
                  <p><strong>Category:</strong> {book.bookCategory}</p>
                  <p><strong>Status:</strong> {book.bookStatus}</p>
                  <p className="description">{book.bookDescription}</p>

                  <button
                    className="delete-btn"
                    onClick={() => deleteBook(book.id)}
                  >
                    Delete
                  </button>
                </div>
              ))
            ) : (
              <p className="empty-text">No books found.</p>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}

export default App;

