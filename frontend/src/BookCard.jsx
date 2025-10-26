import React from "react";

function BookCard({ book }) {
  return (
    <div className="book-card">
      {book.cover_url && (
        <img src={book.cover_url} alt={book.title} className="cover" />
      )}
      <div className="info">
        <h2>{book.title}</h2>
        <p className="author">{book.author}</p>
        <p className="date">{book.date}</p>
        {book.categories && book.categories.length > 0 && (
          <p className="categories">{book.categories.join(", ")}</p>
        )}
        {book.description && (
          <p className="desc">
            {book.description.length > 150
              ? book.description.slice(0, 150) + "..."
              : book.description}
          </p>
        )}
        <a href={book.link} target="_blank" rel="noopener noreferrer">
          View on Google Books →
        </a>
      </div>
    </div>
  );
}

export default BookCard;
