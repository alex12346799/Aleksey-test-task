<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результаты Lalafo</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            padding: 20px;
        }

        .card {
            margin-bottom: 20px;
            box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
        }

        .card img {
            height: 200px;
            object-fit: cover;
        }

        .card-title {
            font-size: 1rem;
            font-weight: 600;
        }

        .price {
            color: #0b78e3;
            font-weight: bold;
        }
    </style>
</head>
<body>

<div class="container">
    <h2 class="mb-4 text-center">Объявления Lalafo</h2>

    <div class="row">
        <#list posts as post>
            <div class="col-md-3">
                <div class="card h-100">
                    <#if post.imageUrl?has_content>
                        <img src="${post.imageUrl}" class="card-img-top" alt="Фото">
                    <#else>
                        <img src="https://placehold.co/300x200?text=No+Image" class="card-img-top" alt="Нет фото">

                    </#if>
                    <div class="card-body">
                        <h5 class="card-title">${post.title}</h5>
                        <p class="price">${post.price}</p>
                        <p class="text-muted small">${post.city}</p>
                        <p class="text-muted small">${post.createdDate}</p>

                        <a href="${post.link}" target="_blank" class="btn btn-primary btn-sm">Открыть на Lalafo</a>
                    </div>
                </div>
            </div>
        </#list>
    </div>
</div>
<hr class="my-4">

<div class="text-center">
    <p class="text-muted mb-1">Ссылка на репозитории</p>
    <a href="https://github.com/alex12346799/Aleksey-test-task"
       target="_blank"
       class="btn btn-outline-dark btn-sm">
        GitHub — Aleksey-test-task
    </a>
</div>

</body>
</html>
