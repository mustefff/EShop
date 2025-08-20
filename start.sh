#!/bin/bash

echo "🚀 Démarrage de l'application E-shop Simple..."

# Vérifier si Docker est installé
if ! command -v docker &> /dev/null; then
    echo "❌ Docker n'est pas installé. Veuillez installer Docker pour continuer."
    exit 1
fi

if ! command -v docker-compose &> /dev/null; then
    echo "❌ Docker Compose n'est pas installé. Veuillez installer Docker Compose pour continuer."
    exit 1
fi

echo "✅ Docker et Docker Compose sont installés"

# Arrêter les conteneurs existants s'ils existent
echo "🛑 Arrêt des conteneurs existants..."
docker-compose down

# Construire et démarrer les services
echo "🔨 Construction et démarrage de l'application..."
docker-compose up --build -d

# Attendre que les services soient prêts
echo "⏳ Attente du démarrage des services..."
sleep 30

# Vérifier l'état des services
echo "🔍 Vérification de l'état des services..."
docker-compose ps

echo ""
echo "🎉 Application E-shop Simple démarrée avec succès!"
echo ""
echo "📋 URLs de l'application:"
echo "   • Application E-shop: http://localhost:8080"
echo "   • Swagger UI:         http://localhost:8080/swagger-ui.html"
echo "   • API Docs:           http://localhost:8080/api-docs"
echo ""
echo "🗄️  Base de données MySQL: localhost:3306"
echo "   • Database: eshop_db"
echo "   • Username: eshop_user"
echo "   • Password: eshop_password"
echo ""
echo "🔗 Endpoints API disponibles:"
echo "   • GET  /api/users"
echo "   • GET  /api/categories"
echo "   • GET  /api/products"
echo "   • GET  /api/orders"
echo "   • POST /api/users"
echo "   • POST /api/categories"
echo "   • POST /api/products"
echo "   • POST /api/orders"
echo ""
echo "Pour arrêter l'application: docker-compose down"
