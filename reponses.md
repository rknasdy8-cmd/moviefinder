Q1 c'est la balise <intent-filter> de l'<activity> MainActivity, avec <action android:name="android.intent.action.MAIN" /> et <category android:name="android.intent.category.LAUNCHER" />.
Q2 minSdk = 24
targetSdk = 37
compileSdk = version = 37
minSdk est la version d'Android la plus ancienne supportée.
targetSdk est la version pour laquelle l'appli a été testée et adaptée.
compileSdk est la version de l'API utilisée pour compiler.
Q3 res/mipmap-* contient les icônes de lancement, en plusieurs versions (mdpi, hdpi, xhdpi, etc.) selon la densité d'écran, pour que l'icône reste nette sur tous les appareils.