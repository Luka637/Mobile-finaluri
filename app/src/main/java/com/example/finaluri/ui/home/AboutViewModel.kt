package com.example.finaluri.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

// "შესახებ" სექციის მონაცემების მართვის ViewModel
class AboutViewModel : ViewModel() {

    // შესავალი ტექსტის LiveData
    private val _introText = MutableLiveData<String>()
    val introText: LiveData<String> = _introText

    // ფუნქციების/მახასიათებლების ტექსტის LiveData
    private val _featuresText = MutableLiveData<String>()
    val featuresText: LiveData<String> = _featuresText

    // ისტორიის ტექსტის LiveData
    private val _historyText = MutableLiveData<String>()
    val historyText: LiveData<String> = _historyText

    init {
        // მონაცემების ჩატვირთვა ინიციალიზაციისას
        loadAboutContent()
    }

    // ტექსტური მონაცემების მომზადება
    private fun loadAboutContent() {
        // შესავალი ტექსტის
        _introText.value =
            "Game Center is your go-to place for the latest in gaming. Our platform brings together news, trends, and a passionate community of gamers worldwide."

        // ფუნქციების ტექსტი
        _featuresText.value = "• Up-to-date information on trending games\n" +
                "• Super cool fresh wallpapers\n" +
                "• Community reviews and feedback"

        // თამაშების ისტორიის ტექსტი
        _historyText.value =
            "Video games have come a long way since the early days of pixelated screens and coin-operated arcade machines. What began as simple blips on a screen in classics like Pong (1972) quickly grew into a creative and technical revolution. The late 70s and early 80s brought us icons like Space Invaders, Donkey Kong, and Pac-Man—games that introduced the world to competitive high scores and legendary characters.\n\n" +
                    "In the 1980s and 90s, home consoles like the Nintendo Entertainment System (NES) and Sega Genesis brought gaming into the living room. Franchises like Super Mario Bros., The Legend of Zelda, Street Fighter, and Sonic the Hedgehog became household names. This era laid the foundation for storytelling, gameplay mechanics, and character-driven design.\n\n" +
                    "The late 90s and early 2000s marked the transition to 3D gaming with systems like the PlayStation, Nintendo 64, and Xbox. Games such as Final Fantasy VII, Halo, and Ocarina of Time showed the potential of immersive worlds and cinematic storytelling. Multiplayer gaming began to thrive, both on consoles and PCs, with titles like Counter-Strike and World of Warcraft.\n\n" +
                    "Today, video games are a cultural powerhouse. We've entered the era of high-definition graphics, virtual reality, and massive online communities. Blockbusters like God of War, The Last of Us, Fortnite, and Call of Duty: Warzone showcase the emotional depth, realism, and scale modern games can achieve. Indie games like Hades and Stardew Valley also prove that passion and creativity can shine even without a big studio.\n\n" +
                    "At Game Center, we honor both the roots and the future of gaming. Whether you're a fan of retro consoles, love collecting cartridges, enjoy competitive esports, or just want to explore rich story-driven worlds — there's something here for you. Gaming is more than entertainment — it's a shared experience, a community, and for many, a way of life."
    }
}