@import gg.jte.Content

@param String title
@param Content content
<html lang="pt-BR">
<head>
    <link href="https://cdn.jsdelivr.net/npm/daisyui@5" rel="stylesheet" type="text/css"/>
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
    <title>${title}</title>
</head>
<body>
<header>
@template.components.shared.Navbar()
</header>
<main>
    ${content}
</main>
<footer>

</footer>
</body>
</html>