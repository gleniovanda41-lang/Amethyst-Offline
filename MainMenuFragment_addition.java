// ADICIONE ESTAS LINHAS em MainMenuFragment.java
// Depois da linha 49 (Button mDiscordButton = ...)

        Button mLuizLauncherButton = view.findViewById(R.id.luizlauncher_button);

// E adicione esta linha depois da linha 60 (mDiscordButton.setOnClickListener...)

        mLuizLauncherButton.setOnClickListener(v -> Tools.openURL(requireActivity(), getString(R.string.luizlauncher_url)));
