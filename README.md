# 🕐 World Clock - Multiple Time Zones

Aplicativo Android que exibe a hora atual em múltiplos fusos horários simultaneamente.

## ✨ Features

- ✅ Visualize horas em 8 fusos horários diferentes
- ✅ Atualização em tempo real (a cada segundo)
- ✅ Interface moderna com tema escuro
- ✅ Design responsivo e intuitivo
- ✅ Compilação automática com GitHub Actions

## 🌍 Fusos Horários Inclusos

- 🇺🇸 America/New_York (EDT)
- 🇬🇧 Europe/London (BST)
- 🇫🇷 Europe/Paris (CEST)
- 🇯🇵 Asia/Tokyo (JST)
- 🇦🇺 Australia/Sydney (AEDT)
- 🇺🇸 America/Los_Angeles (PDT)
- 🇸🇬 Asia/Singapore (SGT)
- 🇧🇷 America/Sao_Paulo (BRT)

## 📱 Como Usar

### Download do APK

1. Acesse a aba **Actions** do repositório
2. Clique no workflow **Build APK** mais recente
3. Baixe o artifact **app-debug**
4. Instale o APK no seu Android

### Instalação Manual

```bash
git clone https://github.com/Clayton-Modder/Samp-01.git
cd Samp-01
./gradlew assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 🔧 Desenvolvimento

### Requisitos

- Android Studio 4.0+
- Android SDK 21+
- JDK 11+
- Gradle 6.7+

### Build Local

```bash
./gradlew build
./gradlew assembleDebug
```

## 🚀 GitHub Actions

O projeto está configurado com GitHub Actions que:
- Compila automaticamente a cada push
- Gera APK automaticamente
- Armazena o APK como artifact

## 📄 Estrutura do Projeto

```
Samp-01/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/samp01/
│   │   │   ├── MainActivity.java
│   │   │   └── TimeZoneClockActivity.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   └── activity_timezone_clock.xml
│   │   │   ├── values/
│   │   │   └── drawable/
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── .github/
│   └── workflows/
│       └── build.yml
├── build.gradle
├── settings.gradle
└── README.md
```

## 💡 Features Futuras

- [ ] Adicionar/remover fusos horários dinamicamente
- [ ] Salvar preferências de fusos horários
- [ ] Alarmes para múltiplos fusos horários
- [ ] Conversor de horários
- [ ] Temas personalizáveis

## 📝 Licença

MIT License - Livre para usar e modificar

## 👨‍💻 Autor

**Clayton Modder**
- GitHub: [@Clayton-Modder](https://github.com/Clayton-Modder)

---

⭐ Se gostou do projeto, deixe uma estrela! ⭐