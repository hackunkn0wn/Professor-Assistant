const repository = "hackunkn0wn/Professor-Assistant";
const releaseFeedUrl = `https://api.github.com/repos/${repository}/releases?per_page=10`;

const menuButton = document.querySelector(".menu-toggle");
const siteNav = document.querySelector("#site-nav");

menuButton.addEventListener("click", () => {
  const isOpen = menuButton.getAttribute("aria-expanded") === "true";
  menuButton.setAttribute("aria-expanded", String(!isOpen));
  siteNav.classList.toggle("is-open", !isOpen);
});

siteNav.querySelectorAll("a").forEach((link) => {
  link.addEventListener("click", () => {
    menuButton.setAttribute("aria-expanded", "false");
    siteNav.classList.remove("is-open");
  });
});

document.querySelector("#current-year").textContent = new Date().getFullYear();

const revealObserver = new IntersectionObserver((entries, observer) => {
  entries.forEach((entry) => {
    if (entry.isIntersecting) {
      entry.target.classList.add("is-visible");
      observer.unobserve(entry.target);
    }
  });
}, { threshold: 0.12 });

document.querySelectorAll(".reveal").forEach((element) => revealObserver.observe(element));

function setReleaseFallback(message) {
  document.querySelector("#release-version").textContent = "IN DEVELOPMENT";
  document.querySelector("#release-title").textContent = "The first release is on its way";
  document.querySelector("#release-summary").textContent = message;
  document.querySelector("#release-date").textContent = "NO RELEASE YET";
  document.querySelector("#release-size").textContent = "ANDROID · APK";
  const downloadButton = document.querySelector("#download-button");
  downloadButton.removeAttribute("href");
  downloadButton.classList.add("is-disabled");
  downloadButton.setAttribute("aria-disabled", "true");
  document.querySelector("#download-label").textContent = "No APK available yet";
  document.querySelector("#release-footnote").textContent = "Follow the project for release announcements.";
}

function truncate(text, limit = 170) {
  const cleanText = text.replace(/[#*_`[\]()>!-]/g, "").replace(/\s+/g, " ").trim();
  return cleanText.length > limit ? `${cleanText.slice(0, limit).trimEnd()}…` : cleanText;
}

async function loadLatestRelease() {
  try {
    const response = await fetch(releaseFeedUrl, {
      headers: { Accept: "application/vnd.github+json" },
      cache: "no-store",
    });

    if (!response.ok) throw new Error(`Release feed returned ${response.status}`);

    const releases = await response.json();
    const release = releases.find((item) => !item.draft);
    if (!release) {
      setReleaseFallback("No public APK release has been published yet. When a release is ready, its download will appear here.");
      return;
    }

    const apk = release.assets.find((asset) => asset.name.toLowerCase().endsWith(".apk"));
    document.querySelector("#release-kind").textContent = release.prerelease
      ? "ANDROID TEST BUILD"
      : "LATEST RELEASE";
    document.querySelector("#release-version").textContent = release.tag_name;
    document.querySelector("#release-title").textContent = release.name || `Professor ${release.tag_name}`;
    document.querySelector("#release-summary").textContent = release.body
      ? truncate(release.body)
      : "A new Professor build is available. Review the release notes before installing.";
    document.querySelector("#release-date").textContent = new Date(release.published_at).toLocaleDateString(undefined, {
      year: "numeric",
      month: "short",
      day: "numeric",
    }).toUpperCase();
    document.querySelector("#release-size").textContent = apk
      ? `APK · ${(apk.size / (1024 * 1024)).toFixed(1)} MB`
      : "APK BUILD IN PROGRESS";

    const downloadButton = document.querySelector("#download-button");
    if (apk) {
      downloadButton.href = apk.browser_download_url;
      downloadButton.classList.remove("is-disabled");
      downloadButton.removeAttribute("aria-disabled");
      document.querySelector("#download-label").textContent = "Download Android APK";
      document.querySelector("#release-footnote").textContent = release.prerelease
        ? "Test pre-release · Debug APK · For Android testing only."
        : "Debug build from GitHub Releases · Check compatibility before sideloading.";
    } else {
      downloadButton.removeAttribute("href");
      downloadButton.classList.add("is-disabled");
      downloadButton.setAttribute("aria-disabled", "true");
      document.querySelector("#download-label").textContent = "APK is being prepared";
      document.querySelector("#release-footnote").textContent = "The published release is visible; its APK will appear here as soon as the build finishes.";
    }
  } catch (error) {
    console.error("Could not load Professor releases:", error);
    setReleaseFallback("The release feed could not be reached right now. Open GitHub Releases to check for the latest build.");
  }
}

loadLatestRelease();
