# Halifax Card Committee - Mobile App Development Final Project


> A community-driven directory that helps people in Halifax find trading card game shops and resellers, and discover where to buy cards, bundles, and packs.

<!-- Optional: add badges here (build status, license, version, etc.) -->
<!-- ![License](https://img.shields.io/badge/license-MIT-blue) -->

**Maintained by:** Halifax Card Committee Dev Team

---

## Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Who Is This For?](#who-is-this-for)
- [Getting Started](#getting-started)
- [Roadmap](#roadmap)
- [Contributing](#contributing)
- [Contact](#contact)
- [Acknowledgments](#acknowledgments)

---

## About the Project

Trading card game (TCG) players often struggle to find local shops that stock the products they need, or simply don't know where to look. This project aims to bring card shops and resellers together in one place so anyone can find what they're after.

<!-- Add a short paragraph on the problem this project solves and why it exists. -->

### Screenshots / Demo

| Map | Shop details | Favourited |
| --- | --- | --- |
| ![Map](docs/images/map.png) | ![Shop details](docs/images/details.png) | ![Favourited](docs/images/favourited.png) |

| Favourites | No favourites |
| --- | --- |
| ![Favourites](docs/images/favourites.png) | ![No favourites](docs/images/favourites-empty.png) |

### Built With

<!-- List your languages, frameworks, and tools. -->

- Kotlin (Language)
- Mapbox (Location)
- Android Room (Database)

---

## Features

<!-- Summarize the key things the project can do. -->

- Locate Card Shops in the HFX area
- View In-depth details of each shop (Open/Close Time, Products, Rating)
- Favourite and view shops of users choice 

---

## Who Is This For?

This project is for anyone with an interest in card games, at any level:

- **Newcomers:** just starting out and looking for a first shop or starter products.
- **Enthusiasts:** knowledgeable players looking for specific cards, bundles, or packs.
- **Veterans:** experienced collectors and competitors who want to discover new shops and resellers.

---

## Getting Started
<!-- Explain how someone can set the project up locally. -->

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable version)
- An Android emulator or a physical Android device with location turned on
- A free [Mapbox account](https://account.mapbox.com/auth/signup/) (needed for the map)

### Configuration

The map uses Mapbox, which needs an access token. The token isn't included in this repository, so you'll need your own.

1. Sign in to your [Mapbox account](https://account.mapbox.com/) and open the **Tokens** page.
2. Copy your **Default public token** (it starts with `pk.`).
3. In Android Studio, create this file:

   `app/src/main/res/values/mapbox_access_token.xml`

4. Paste in the following, replacing `YOUR_TOKEN_HERE` with your token:

   ```xml
   <?xml version="1.0" encoding="utf-8"?>
   <resources xmlns:tools="http://schemas.android.com/tools">
       <string name="mapbox_access_token" translatable="false" tools:ignore="UnusedResources">YOUR_TOKEN_HERE</string>
   </resources>
   ```

5. Sync Gradle and run the app.

> **Note:** This file is listed in `.gitignore`, so your token won't be committed. Please keep it that way and never push your token to GitHub.

### Installation

1. Clone the repository
   ```sh
   git clone https://github.com/joshuaheath/HCC-MOBI-FinalProject.git
   ```
2. Navigate into the project folder
   ```sh
   cd HCC-MOBI-FinalProject
   ```
---
## Roadmap

<!-- Track planned features and progress. -->

- [x] Initial idea and planning
- [x] Locate Card Shops in the HFX area
- [x] In-depth details of each shop
- [x] Favorite Shop locations

<!-- See the [open issues](../../issues) for a full list of proposed features and known issues. -->
---

## Contributing

Contributions are welcome and appreciated. <!-- Adjust this section to match how you want to work. -->

1. Fork the project
2. Create your feature branch (`git checkout -b feature/YourFeature`)
3. Commit your changes (`git commit -m "Add YourFeature"`)
4. Push to the branch (`git push origin feature/YourFeature`)
5. Open a Pull Request

### Adding or Correcting a Shop Listing
1. Navigate to the seed file at 'app/src/main/java/com/example/hcc_mobi_finalproject/data/SeedData.kt'
2. Locate the shop you want to correct, or if adding a new one scroll to the bottom
3. Add/Change the the shop objects properties ensuring it follows the others

---

## Contact

**'Halifax Card Committee' Dev Team**

Developer Name: **Joshua Heath** (Project Manager)
- Email: GameFHeath@Gmail.com
- Github: [JoshuaH-Profile](https://github.com/joshuaheath)

Developer Name: **Kamali Thomas** (Graphic Designer)
- Email: W0524166@campus.nscc.ca
- Github: [T-T-Thomas-Profile](https://github.com/T-T-Thomas)

Developer Name: **Jason McKenna** (Developer)
- Email: W0496122@campus.nscc.ca
- Github: [JasonM-Profile](https://github.com/XCdAVtA)

Developer Name: **Zachary** (UI & Color Designer)
- Email: W0293731@nscc.ca
- Github: [Zachary-Profile](https://github.com/Squigglesmighty)

Developer Name: **Kiera** (Developer)
- Email: k.junefiander@gmail.com
- Github: [Kiera-J-Profile](https://github.com/Kiera-J)

---

## Acknowledgments
- [Mapbox (Location Service)](https://www.mapbox.com/)
- [Android Room (Database Service)](https://developer.android.com/training/data-storage/room)
