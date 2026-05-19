import { useState } from "react";
import "./App.css";
import "bootstrap/dist/css/bootstrap.css";

const initialPhotos = [
  { id: 0, alt: "Mak", filename: "obraz1.jpg", category: 1, downloads: 35 },
  { id: 1, alt: "Bukiet", filename: "obraz2.jpg", category: 1, downloads: 43 },
  {
    id: 2,
    alt: "Dalmatyńczyk",
    filename: "obraz3.jpg",
    category: 2,
    downloads: 2,
  },
  {
    id: 3,
    alt: "Świnka morska",
    filename: "obraz4.jpg",
    category: 2,
    downloads: 53,
  },
  {
    id: 4,
    alt: "Rotwailer",
    filename: "obraz5.jpg",
    category: 2,
    downloads: 43,
  },
  { id: 5, alt: "Audi", filename: "obraz6.jpg", category: 3, downloads: 11 },
  { id: 6, alt: "kotki", filename: "obraz7.jpg", category: 2, downloads: 22 },
  { id: 7, alt: "Róża", filename: "obraz8.jpg", category: 1, downloads: 33 },
  {
    id: 8,
    alt: "Świnka morska",
    filename: "obraz9.jpg",
    category: 2,
    downloads: 123,
  },
  {
    id: 9,
    alt: "Foksterier",
    filename: "obraz10.jpg",
    category: 2,
    downloads: 22,
  },
  {
    id: 10,
    alt: "Szczeniak",
    filename: "obraz11.jpg",
    category: 2,
    downloads: 12,
  },
  {
    id: 11,
    alt: "Garbus",
    filename: "obraz12.jpg",
    category: 3,
    downloads: 321,
  },
];

function App() {
  const [photos, setPhotos] = useState(initialPhotos);
  const [showFlowers, setShowFlowers] = useState(true);
  const [showAnimals, setShowAnimals] = useState(true);
  const [showCars, setShowCars] = useState(true);

  const handleDownload = (id) => {
    setPhotos((prevPhotos) =>
      prevPhotos.map((photo) =>
        photo.id === id ? { ...photo, downloads: photo.downloads + 1 } : photo,
      ),
    );
  };

  const visiblePhotos = photos.filter((photo) => {
    if (photo.category === 1) return showFlowers;
    if (photo.category === 2) return showAnimals;
    if (photo.category === 3) return showCars;
    return true;
  });

  return (
    <div className="app">
      <h1>Kategorie zdjęć</h1>

      <div className="switches">
        <div className="form-check form-switch">
          <input
            className="form-check-input"
            type="checkbox"
            id="flowersSwitch"
            checked={showFlowers}
            onChange={(e) => setShowFlowers(e.target.checked)}
          />
          <label className="form-check-label" htmlFor="flowersSwitch">
            Kwiaty
          </label>
        </div>

        <div className="form-check form-switch">
          <input
            className="form-check-input"
            type="checkbox"
            id="animalsSwitch"
            checked={showAnimals}
            onChange={(e) => setShowAnimals(e.target.checked)}
          />
          <label className="form-check-label" htmlFor="animalsSwitch">
            Zwierzęta
          </label>
        </div>

        <div className="form-check form-switch">
          <input
            className="form-check-input"
            type="checkbox"
            id="carsSwitch"
            checked={showCars}
            onChange={(e) => setShowCars(e.target.checked)}
          />
          <label className="form-check-label" htmlFor="carsSwitch">
            Samochody
          </label>
        </div>
      </div>

      <div className="gallery">
        {visiblePhotos.map((photo) => (
          <div key={photo.id} className="photo-card">
            <img
              src={`/assets/${photo.filename}`}
              alt={photo.alt}
              className="photo"
            />
            <h4>Pobrań: {photo.downloads}</h4>
            <button onClick={() => handleDownload(photo.id)}>Pobierz</button>
          </div>
        ))}
      </div>
    </div>
  );
}

export default App;
