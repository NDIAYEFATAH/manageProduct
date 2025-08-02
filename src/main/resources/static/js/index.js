$(document).ready(function () {
    // Charger les catégories dans le select
    $.ajax({
        url: '/categories/liste',
        method: 'GET',
        success: function(response) {
            console.log('Catégories chargées :', response);
            // console.log("Réponse des catégories", response);
            var select = $("#addCategorie");
            select.empty().append('<option value="">Sélectionnez une catégorie</option>');
            response.forEach(function(categorie) {
                select.append(`<option value="${categorie.id}">${categorie.libelle}</option>`);
            });
        },
        error: function(xhr, status, error) {
            console.error('Erreur lors du chargement des catégories :', xhr.responseText);
        }
    });



    // Ajouter un produit
    // Ajouter un produit
    $("#addProductForm").submit(function (e) {
        e.preventDefault();

        var produit = {
            reference: $("#addReference").val(),
            designation: $("#addDesignation").val(),
            prix: parseFloat($("#addPrix").val()),
            quantite: parseInt($("#addQuantite").val()),
            categorie_id: $("#addCategorie").val(), // ID de la catégorie
        };

        console.log("Produit à envoyer:", produit); // Débogage

        $.ajax({
            type: "POST",
            url: "/produits/ajouter",
            contentType: "application/json",
            data: JSON.stringify(produit),
            headers: { "Content-Type": "application/json" }, // Ajout de l'en-tête
            success: function (response) {
                console.log("Réponse du serveur :", response);
                alert("Produit ajouté avec succès !");
                $("#addProductModal").modal("hide");
                $("#addProductForm")[0].reset();
            },
            error: function (xhr) {
                console.error("Erreur :", xhr.responseText);
                alert("Erreur lors de l'ajout du produit : " + xhr.responseText);
            },
        });
    });

});
