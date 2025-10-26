import React, { useState } from "react";
import BookCard from "./BookCard";
import "./App.css";

function App() {
  const [query, setQuery] = useState("");
  const [filter, setFilter] = useState("All");
  const [books, setBooks] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [page, setPage] = useState(0);
  const [hasNext, setHasNext] = useState(false);

  const maxResults = 10; // results per page
  const backendUrl = "http://localhost:8080/api";

  const fetchBooks = async (q, f, p) => {
      console.log("req sending");
    setLoading(true);
    setError("");
    try {
      const res = await fetch(
        `${backendUrl}/books/search?query=${encodeURIComponent(
          q
        )}&startIndex=${p * maxResults}&maxResults=${maxResults}&filter=${f}`
      );
      console.log("req sent");
      if (!res.ok) throw new Error("Failed to fetch data");
      const data = await res.json();
      setBooks(data);
      // If results returned < maxResults, it means no more pages
      setHasNext(data.length === maxResults);
    } catch (err) {
      setError("Error fetching books.");
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = (e) => {
    e.preventDefault();
    if (!query.trim()) return;
    setPage(0);
    console.log("sending")
    fetchBooks(query, filter, 0);
  };

  const handleNext = () => {
    const newPage = page + 1;
    setPage(newPage);
    fetchBooks(query, filter, newPage);
    window.scrollTo({ top: 0, behavior: 'smooth' })
  };

  const handlePrev = () => {
    const newPage = Math.max(page - 1, 0);
    setPage(newPage);
    fetchBooks(query, filter, newPage);
  };

  return (
    <div className="app">
      <h1>Book Finder</h1>
      <form className="search-bar" onSubmit={handleSearch}>
        <input
          type="text"
          placeholder="Search for books..."
          value={query}
          onChange={(e) => setQuery(e.target.value)}
        />
        <select value={filter} onChange={(e) => setFilter(e.target.value)}>
          <option>All</option>
          <option>Title</option>
          <option>Author</option>
        </select>
        <button type="submit">Search</button>
      </form>

      {loading && <p>Loading...</p>}
      {error && <p className="error">{error}</p>}

      <div className="results">
        {books.length > 0 &&
          books.map((book, i) => <BookCard key={i} book={book} />)}
      </div>

      {books.length > 0 && !loading && (
        <div className="pagination">
          <button onClick={handlePrev} disabled={page === 0}>
            ← Prev
          </button>
          <span>Page {page + 1}</span>
          <button onClick={handleNext} disabled={!hasNext}>
            Next →
          </button>
        </div>
      )}
    </div>
  );
}

export default App;
