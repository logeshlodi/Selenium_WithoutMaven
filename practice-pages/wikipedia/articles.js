// The few article titles the local Wikipedia copy knows, shared by index.html and search-redirect.html.
const articles = {
  "Game of Thrones": "American fantasy drama TV series (2011–2019)",
  "Game of Thrones (franchise)": "American fantasy media franchise",
  "A Game of Thrones": "1996 novel by George R. R. Martin",
  "Game of Thrones season 1": "Season of television series",
  "Game of Thrones season 8": "Season of television series",
  "Agni": "Hindu god of fire",
  "12 Angry Men (1957 film)": "Film by Sidney Lumet",
  "Theni": "City in Tamil Nadu, India"
};
const articleUrl = title => "article.html?title=" + encodeURIComponent(title);
// An exact title opens the article, anything else the list of search results
function searchUrl(text) {
  const query = (text || "").trim();
  const exact = Object.keys(articles).find(t => t.toLowerCase() === query.toLowerCase());
  return exact ? articleUrl(exact) : "results.html?search=" + encodeURIComponent(query);
}
