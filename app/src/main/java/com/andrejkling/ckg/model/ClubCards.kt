package com.andrejkling.ckg.model

// Club cards: the 52 Self-Transcendence practices.
// Text from the Self-Transcendence iOS Exercise.swift (the complete, checked source): practice, poem,
// source and the source links. Pictures are drawable/exer_N.png.

data class ClubCard(
    val title: String,
    val imageRes: String,   // drawable name, e.g. exer_2
    val description: String,
    val practice: String,
    val poem: String,
    val source: String,
    val sourceUrls: List<String> = emptyList()
)

val clubCards: List<ClubCard> = listOf(
    ClubCard(
        title = "Do not criticize",
        imageRes = "exer_1",
        description = "Week 1 · Daily Exercise",
        practice = "Not only my Puerto Rican disciples, but all my disciples need to develop mutual appreciation. When you have private meetings, please appreciate one another. If somebody has done something wrong, ignore it totally. Think that you yourself have done that stupid thing. The time that you spend finding fault with someone or that someone spends finding fault with you is a sheer waste. See only the good qualities of others. If someone has done something good, appreciate it. If you have done something good, others should appreciate you. In that way, you are going forward. Otherwise, you can never make any progress. To make progress means to see only good things in everybody. God sees only good things in us. Bad people see only bad things in everybody.\n\nSpiritual Masters try to see the good qualities of their disciples. Unfortunately, some disciples try to see only bad qualities in their Master. They say, \"Master did not smile at me, but he smiled at this fellow and that fellow.\" They should say, \"Who cares whether Master smiles at me or not, as long as I can serve him?\"\n\nAlways look for the good things in others. Bad things forget, or say, \"If I had been in his position, perhaps I would have done the same thing or even worse.\" If somebody has done something wrong, either ignore it or simply say, \"You have done this, but perhaps you could have done something better.\" Always remain in the world of encouragement.\n\nOur Centres will flourish only if there is encouragement.\n\nSuggested Exercise:\nUntil you get the next exercise (in 7 to 13 days) — do not criticize anybody or anything, be it in the disciple world or in the outside world.\n\nMake an effort to encourage (or say something positive to) at least one person per day.\n\nIf nobody is around you, call a friend and do the same over the phone.",
        poem = "The sincere seeker\nNever walks alone.\nThe Supreme is always\nBy his side.",
        source = "Sri Chinmoy answers, part 25, page 38",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-880")
    ),
    ClubCard(
        title = "Conquer the Ego",
        imageRes = "exer_2",
        description = "Week 2 · Daily Exercise",
        practice = "In the spiritual life the easiest way to conquer ego is to offer gratitude to God for five minutes daily. If you cannot offer gratitude for five minutes, then offer it for one minute.\n\nWhen you offer your gratitude, you will feel that inside you a sweet, fragrant and beautiful flower is growing. That is the flower of humility.\n\nWhen you discover the flower of humility inside you, you will feel that your consciousness has covered the length and breadth of the universe.\n\nThink of the blade of grass — we trample upon it, but it never complains. Through this, we learn humility and oneness with Mother Earth and the infinite Vast.\n\nIn the spiritual life we grow humility through conscious gratitude. Once humility blossoms, the ego disappears and transforms into universal oneness.\n\nSuggested Exercise:\nOffer gratitude to God 5 times\n— or —\nOffer gratitude once for 5 minutes",
        poem = "A minute of gratitude\nTo God\nCan offer a man\nNot merely hours\nBut days of joy.",
        source = "Sri Chinmoy — Two Devouring Brothers",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/tdb-2")
    ),
    ClubCard(
        title = "A Special Path",
        imageRes = "exer_3",
        description = "Week 3 · Daily Exercise",
        practice = "Be consciously aware.\n\nIf you want to make the fastest progress,\nAt least seven times a day,\nPerhaps for only five seconds,\nBut with a very strong inner intensity,\nBe consciously aware of your spirituality.\nYou are on a very, very special path.\nYou are not an ordinary, unanspiring person.\nYou are a chosen instrument of the Supreme.\n\nSuggested Exercise:\nLearn the poem by heart and repeat it at 7 different times during the day — not just mechanically, but \"with a very strong inner intensity.\"",
        poem = "You are on a very, very special path.\nYou are not an ordinary, unanspiring person.\nYou are a chosen instrument of the Supreme.",
        source = "Sri Chinmoy — Ten Thousand Flower-Flames, part 52",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/ff-5141")
    ),
    ClubCard(
        title = "Forgiveness",
        imageRes = "exer_4",
        description = "Week 4 · Daily Exercise",
        practice = "My advice to all of you, my spiritual children, is always to see the light inside you. That light will always see what has to be seen. If you are worrying, do not worry. If you are thinking that the past is discouraging, do not think of the past. At every moment we have to illumine ourselves and also forgive ourselves. God will forgive us, true. God does forgive us, but we do not forgive ourselves. We think about the past: \"I did this wrong thing, I did that wrong thing.\" If we pray to God, God will forgive us. But we do not forget what we have done wrong — no! And sometimes it happens that even when God has definitely forgiven us, we think that God has not forgiven us.\n\nQuestion: I am too sensitive. My feelings get hurt too easily.\n\nSri Chinmoy: When somebody says something to you and you are hurt, your forgiveness-power is infinitely more powerful than the attack you have received. If someone has attacked you, you think of your own weapon, and pay him back. You have to take the insult and give him back the real punishment, which is forgiveness. If you also insult the person, you are fighting back on the same level, and no one knows who will win. You will be like soldiers, infantry, fighting. If a plane drops a bomb from above, what can the poor infantry do? So when someone attacks you, remember your forgiveness-power. Then immediately go and drop your forgiveness-bomb. It is the most powerful weapon in God's creation. If you do that, those people will not be able to attack you because you have weakened them with your forgiveness-bomb.\n\nSuggested Exercise:\nIn the morning: First ask to be forgiven by God, then see the light inside yourself and forgive your own past.\n\nDuring the day: Always be ready not to hit back when you are attacked, but to forgive the other person immediately.",
        poem = "When somebody says something to you and you are hurt,\nyour forgiveness-power is infinitely more powerful\nthan the attack you have received.",
        source = "Sri Chinmoy — Oneness-Reality and Perfection-Divinity",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/bld-21", "https://www.srichinmoylibrary.com/or-10")
    ),
    ClubCard(
        title = "Speed",
        imageRes = "exer_5",
        description = "Week 5 · Daily Exercise",
        practice = "From aspiration we get speed. From dedication we get speed. From manifestation we get speed. Aspiration we have to maintain. Dedication we have to maintain. Surrender we have to maintain. We must aspire, we must dedicate ourselves and again, we must manifest God's Light. But along with aspiration, there should be surrender. Along with dedication, there should be surrender. Along with manifestation, there should be surrender. If unconditional surrender is available in our aspiration, in our dedication and in our manifestation, then we will definitely get the fastest speed.\n\nYou are aspiring. There should be surrender in your aspiration. You are dedicating yourself. There should be surrender in your dedication. You are manifesting God's Light. There should be surrender in your manifestation. If there is surrender in your aspiration, dedication and manifestation, then your speed will be faster than the fastest.\n\nSuggested Exercise:\nRepeat this poem at 7 different times during the day.",
        poem = "Just by repeating,\n\"I am all ready\nTo surrender myself totally\nTo my Lord Supreme,\"\nWe can develop unimaginable speed\nIn our spiritual life.",
        source = "Sri Chinmoy — Seventy-Seven Thousand Service-Trees, part 35",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/rf-96", "https://www.srichinmoylibrary.com/st-34204")
    ),
    ClubCard(
        title = "Divine Qualities",
        imageRes = "exer_6",
        description = "Week 6 · Daily Exercise",
        practice = "If you do not see the divine qualities in another person, you will feel that you are seeing a tiger, a snake, a panther, a bull or some other animal; you will see jealousy, doubt, fear or other negative qualities. When you see undivine qualities in others, you have to feel that these are ferocious animals. Then what will happen? Those ferocious animals will devour you. If you see a tiger in front of you, do you think the tiger will just go away? The very nature of a tiger is to devour you. If you see the undivine qualities in others, then immediately those ferocious animals will come and devour you.\n\nOn the other hand, if you see in each person a divine child, or a beautiful flower, or a burning candle symbolising the ascent of the flame of aspiration, you will be full of joy. If you see inside them somebody praying and meditating, or a most luminous, divine child, you will be full of joy. If you see the divine in a person, then your strength, inspiration and aspiration will increase. Every divine quality that you have will increase.\n\nSuggested Exercise:\nBefore you meet somebody, imagine that person as a divine child or a beautiful flower or a burning candle. Choose one of these pictures. Do it with every person you meet.",
        poem = "We can become happy\nOnly by seeing\nThe good and divine qualities\nOf each and every human being.",
        source = "Sri Chinmoy — Aspiration-Glow and Dedication-Flow, part 2",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/ag-33")
    ),
    ClubCard(
        title = "Devotion-Songs",
        imageRes = "exer_7",
        description = "Week 7 · Daily Exercise",
        practice = "Singing immediately inspires us and awakens the slumbering soul in us. Singing purifies our limited consciousness and brings to us universal Harmony. We constantly break the universal Harmony, but when we sing, we build and create this universal Harmony in and around us.\n\nIf you can sing, you have the purest consciousness and perfect harmony in your nature. Nothing delights our soul more than soulful singing. Please sing at home; at home you can sing loudly. Sing in the street or at any other place. Of course in the street you will sing inwardly; otherwise, people will laugh at you.\n\nThe Supreme blesses those who both inwardly and outwardly sing soulful songs. Some people do not have a beautiful singing voice at all, but their voice is deeply appreciated by the Supreme because they sing soulfully. The Supreme does not care for someone who is a very great singer but who sings without any aspiration or devotion. He cares only for the ones who sing wholeheartedly.\n\nI wish all who have consciously become my devoted disciples to sing \"The Supreme\" early in the morning, in the evening or once any time during the day. It only takes three minutes and these three minutes pass away in the twinkling of an eye.\n\nEach soulful song leads us to the Highest because it is the purest flower that can be offered at the Feet of God. When we sing, our whole existence actually becomes a garden of flowers ready to be offered at the Feet of the Supreme.\n\nSuggested Exercise:\nSing the Invocation and two more soulful songs every day.",
        poem = "Every day\nIf you sing a devotion-song,\nYour God-devotion is bound\nTo increase.",
        source = "Sri Chinmoy",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Be cheerful",
        imageRes = "exer_8",
        description = "Week 8 · Daily Exercise",
        practice = "When you are not making progress the way you want to make progress, that is to say, when you are not making the fastest progress, it is because you are making some mistake. But if you become depressed, then you are making your problem worse; you are making another mistake. Depression is not the answer. In the spiritual life you have to try to be as cheerful as possible. Cheerfulness will never help to bring out the undivine in you. If you can be cheerful, then automatically half of your spiritual fever is gone, and you can walk faster.\n\nSuggested Exercise:\nConsciously try to remain always cheerful during the day.",
        poem = "Nothing can equal cheerfulness-treasure.\nThis treasure is infinitely greater\nThan an emperor's wealth.\nTherefore, establish, increase\nAnd continually multiply\nYour cheerfulness-treasure.",
        source = "Sri Chinmoy — Flame-Waves, part 4",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/fw-85")
    ),
    ClubCard(
        title = "Conquering temptation",
        imageRes = "exer_9",
        description = "Week 9 · Daily Exercise",
        practice = "There are various kinds of temptation. One kind of temptation everybody knows, and that is physical temptation, the temptation to lead an ordinary life, a lower life. This temptation tempts us to enter into the pleasure world, the vital world, sex life and all kinds of undivine activities. If we listen to this temptation, it is the death of our spiritual life. If we give in to this temptation, it takes years and years and years to come out of this life.\n\nAnother temptation is aggressive vital temptation. This comes in the form of ego. Like Julius Caesar we want to say, \"I came, I saw, I conquered.\" We are tempted to have everybody come and touch our feet. We want to be powerful and strong so that we can lord it over others. We feel that will give us real satisfaction. When ego comes forward and tempts us, we feel that we are the supreme lord and everybody else is useless.\n\nIn the mental world there is still another kind of temptation. We feel that we know everything, whereas the rest of the world is composed of fools. In the mental world we are tempted to believe that we possess the sea of wisdom and everybody else possesses the sea of ignorance.\n\nThere is one other form of temptation — the temptation to feel that we alone are purity's flood, and that the rest of the world is all impurity. This is a form of ego, but it is different from normal ego. It is very subtle and, at the same time, very damaging.\n\nNow, how can we conquer these forms of temptation? We can conquer them only by surrendering — not to them, but to the divine Light, to the divine Will. We can do it by consciously trying during our meditation to feel that we are the instrument and somebody else is the player. And who is that somebody? It is the Inner Pilot.\n\nWe have to pray to the Supreme during our meditation: \"O Lord, I am Your instrument. I am so grateful that You have accepted me as Your instrument, and I am so grateful that You have made me a conscious instrument. Please use me in Your own Way.\"\n\nIf we can maintain that kind of feeling, there will be no temptation.\n\nSuggested Exercise:\nPray during meditation to be just an instrument of the Supreme.\nFeel during the day that you do everything as an instrument, not as the doer.",
        poem = "If I can become\nAn unconditionally surrendered\nInstrument of God,\nTemptation is bound to avoid me.",
        source = "Sri Chinmoy — Sri Chinmoy speaks, part 10",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/scs-272")
    ),
    ClubCard(
        title = "Smile",
        imageRes = "exer_10",
        description = "Week 10 · Daily Exercise",
        practice = "When you give me your smile, then all the wrong forces that exist outside you, all the wrong forces that you feel between you and me and all the wrong forces that are inside you disappear. Nothing can be more powerful than your own smile and my smile. Immediately when you remember these smiles, you get the strength of ten lions to conquer your frustration, depression, and all the forces that have attacked you.\n\nQuestion: What is the best way to conquer depression?\n\nSri Chinmoy: The easiest and most effective way to conquer depression and all negative forces is to smile inwardly and outwardly with a sincere smile. Smile inwardly and outwardly at your enemy and say, \"Oh, you have come. I am ready to conquer you.\" If this smile is sincere and soulful, you cannot lose.\n\nEvery morning, look at yourself in the mirror. In the morning you may not be able to keep your eyes open, but you can smile, smile. While smiling, try to keep your eyes open. You will look so beautiful! If you can start smiling right from the morning, you will have a wonderful day.\n\nSuggested Exercise:\nSmile at a smiling picture of Guru, smile consciously at people around you, smile also a few times during the day in silence at yourself.",
        poem = "Smile at the world.\nSmile at yourself.\nJust smile, within and without!\nYour fate could have been\nInfinitely worse.",
        source = "Sri Chinmoy — Twenty-Seven Thousand Aspiration-Plants, part 154",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/bld-7", "https://www.srichinmoylibrary.com/tn-30", "https://www.srichinmoylibrary.com/wsi-9")
    ),
    ClubCard(
        title = "Overcome all obstacles",
        imageRes = "exer_11",
        description = "Week 11 · Daily Exercise",
        practice = "During your meditation your mind may resist and obstruct you, but you have to feel that you have something superior to the mind, and that is your heart. Try to get help from your heart. If you feel that the help you are getting from the heart is not enough, then go to the highest, that is, to the soul. Feel that you have and are nothing but the soul. Sincerely repeat, \"I am the soul, I am the soul.\" If you can repeat this soulfully for five minutes, the resistance of the physical mind will go away and only the heart and soul will exist for you.\n\nSuggested Exercise:\nRepeat the poem 7 times a day.",
        poem = "Just repeat again and again:\n\"I am the soul, I am the soul.\"\nYou will definitely be able\nTo unburden yourself\nOf anything standing in your way.",
        source = "Sri Chinmoy — Seventy-Seven Thousand Service-Trees, part 3",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Increase Receptivity through Humility",
        imageRes = "exer_12",
        description = "Week 12 · Daily Exercise",
        practice = "Anything that helps you increase your humility will automatically increase your receptivity. You can concentrate on a blade of grass or a small plot of green grass — anything that you feel is humble. Or you can look at a tree. How humble a tree is! In spite of having countless flowers, fruits and leaves, a tree is always self-giving and serves with such compassionate humility. Anything that makes you feel humble, you should visualise and concentrate on. If you know someone who is sincerely humble, then try to think of that person from time to time to increase your humility. If you increase your humility, you will be able to make the fastest progress. Humility is absolutely necessary, not only for you, but for everybody. Everybody needs to be humble, sincere and pure. In your case, anything that immediately inspires you to develop humility will help you make the fastest progress.\n\nSuggested Exercise:\nEvery day, visualise and concentrate on a tree or identify with somebody who is very humble.",
        poem = "Humility\nIs the expansion of one's real reality\nIn a sweet, illumining and fulfilling way.\nHumility is not the helpless surrender\nTo something or someone else.\nHumility is not a frightened child.\nHumility is real receptivity in us.\nIf we receive with devoted humility,\nThen immediately our receptivity-vessel increases.\nHumility is the secret of secrets\nFor self-expansion,\nFor world-inspiration\nAnd for world-transformation.",
        source = "Sri Chinmoy — Sri Chinmoy answers, part 20",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Learn how to love",
        imageRes = "exer_13",
        description = "Week 13 · Daily Exercise",
        practice = "Love has to be grown here, deep within us. When we see and feel and become love, only then can we offer our love to the rest of humanity.\n\nIf you want to have love for all humanity, then you should know how everybody came into existence. Humanity came into existence from the Source and that Source is God. If you can have love for God at every second of your life, then you will have love for all. You have to know that only God can satisfy you most convincingly. From within you will get the message that only the Source from which you came into existence can satisfy you.\n\nEvery day when you meditate, please say the word 'love' before you start your meditation. When you utter the word 'love', try to feel that your arms, your legs, your eyes and every part of you has increased its capacity. The arm means strength. When you say the word 'love', feel that your arms have become stronger — not for striking anybody, but for working more for humanity. Concentrate on your eyes and feel that you are using them to see only good things in everybody. When you concentrate on your ears, feel that you want to hear only good things, encouraging and inspiring things. Each time you say the word 'love', concentrate on one of your organs. Then concentrate on your inner consciousness and try to expand it. First repeat the word 'love' in a human way with your body, and then in a divine way, with your inner consciousness. Automatically you will have love for God, and when you have love for God, you will feel love for humanity. When you love God, that means you are watering the root — so naturally all the branches and leaves will get water also.\n\nSuggested Exercise:\nDo this exercise before your meditation as described by Guru.",
        poem = "First I have to learn\nHow to love God,\nThen I have to learn\nHow to love myself,\nAnd finally I have to learn\nHow to love the entire world.",
        source = "Sri Chinmoy — Service-boat and love-boatman, part 2",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Selfless service",
        imageRes = "exer_14",
        description = "Week 14 · Daily Exercise",
        practice = "Even if you make the fastest progress in your meditation, the road of devoted service is easier. And if you want to do something for humanity, then you have to offer service. As a seeker, you are looking towards your own realisation. But if you do selfless service, any kind of service, then you are doing it for mankind; whereas if you pray and meditate, you may be doing it only for yourself. Again, while praying and meditating, you can say, \"I am offering the results of my meditation to humanity.\"\n\nOn the practical level, selfless service, devoted service, is so important. While you are doing physical work, at that very moment your concentration is so powerful. If anything goes wrong, the house you are working on may collapse or catch fire. But if you do not meditate sincerely or devotedly, the house remains the same; only your inner progress is delayed. Look at the difference!\n\nSuggested Exercise:\nTry to do some selfless service every day – for the Centre, for a Divine Enterprise, for another disciple or for anybody that is around you.",
        poem = "Human nature\nDoes not change\nAnd cannot change\nWithout selfless service.",
        source = "Sri Chinmoy — Ten Thousand Flower-Flames, part 19",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/bld-21", "https://www.srichinmoylibrary.com/ff-1848")
    ),
    ClubCard(
        title = "Live only in the reality of today",
        imageRes = "exer_15",
        description = "Week 15 · Daily Exercise",
        practice = "The divine approach is to say, \"The reality of today, the reality of this moment, is enough for me. At this moment I am going through so many inner crises and outer obstacles. Outer obstacles and inner crises have captured this moment, so I have to disentangle them.\"\n\nNever think even of the good things from the past. There are millions of good things, but never think of them — no! If you have a hundred dollars of spiritual wealth, just make sure that you deposit it in the safe. By becoming a good person at this very moment, you are adding one more dollar to that amount in the safe. Always add, add, add, and never think of tomorrow.\n\nLive in the eternal Now, today. Only try to become absolutely devoted to God's Will and try to please God in God's own Way. If you want to possess God, you will become a beggar. But if you want to be God's prince, then allow Him to possess you in His own Way.\n\nEvery morning, when the day dawns, only think of that day. Think of how many ways you can make yourself happy, really happy: by doing this and by not doing that; by doing that and by not doing this. By doing and not doing, you have to make your life happy today. Do not think of tomorrow.\n\nMost of the disciples, if not all, not only here but everywhere, are thinking so much of the future, future, future. There is no such thing as the future. Every second, every minute is the future. But if you think of what is going to happen in ten or fifteen years, if you think, \"Let me start accumulating money-power\" or \"Let me save my earthly possessions,\" these thoughts are only elephants that you are inviting to be on your shoulders.\n\nIf you have genuine aspiration, then grow at every moment with your aspiration. And inside your aspiration-light, you will see what God wants you to be, what God wants you to be for Him. If you want to live for yourself, you are bound to be frustrated. No matter what you become or what you were or what you are, you are bound to be frustrated. But if you become what God wants you to be, then there is no happiness that can ever be denied you, for God's infinite Joy and Pride you will then become.\n\nSuggested Exercise:\nDon't think about the future, don't worry about anything, just consciously try to do the right thing today.",
        poem = "Do not allow the past\nTo impose itself on you.\nDo not allow the future\nTo come to you unduly fast.\nJust try to live\nIn your today's peace-world.",
        source = "Sri Chinmoy — Live in the Eternal Now",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/len")
    ),
    ClubCard(
        title = "Obedience",
        imageRes = "exer_16",
        description = "Week 16 · Daily Exercise",
        practice = "Obedience has to be immediate, spontaneous, soulful and full of inner joy. In obedience there is no compulsion. Only if there is constant inner joy will obedience make the disciple absolutely one with the Master's highest Consciousness. So the dearest disciples should be totally surrendered to the Master. This does not mean blind surrender. There is no such thing as blindness. There is only the inner wisdom of identifying oneself with the Highest in one's Master.\n\nSo I wish to tell all the disciples, if you have obedience, you don't need anything else.\n\nSuggested Exercise:\nDo something Guru wants us to do every day that you usually do not do. (Examples: Sing the Invocation/Read Guru's books for 30 min/meditate at 6 in the morning/anything you know that you are not totally obedient).",
        poem = "Obedience, obedience, obedience:\nThe key to self-transcendence.",
        source = "Sri Chinmoy",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "God-reliance in meditation and service",
        imageRes = "exer_17",
        description = "Week 17 · Daily Exercise",
        practice = "If you entirely depend on the physical body, vital or mind, then everything is limited. You cannot go beyond that limit. But if you take help from your soul or from God or from a spiritual Master, then your progress becomes unlimited. There is no fixed rule at that time. If you depend on a higher force, you can go beyond.\n\nMy Lord,\nWhen I pray, it is all wrong.\nWhen I meditate, it is all wrong.\nWhen I serve, it is all wrong.\nMy Lord, what can I do?\n\n\"My child,\nBefore you pray,\nAsk Me to pray in and through you.\nBefore you meditate,\nAsk Me to meditate in and through you.\nBefore you serve,\nAsk Me to serve in and through you.\nGive Me the full responsibility.\nYou just be the witness.\nWatch Me, what I do and how I do it.\"\n\nSuggested Exercise:\nBefore your meditation and before every action during the day, ask God (or Guru or the Supreme) to act through you.",
        poem = "We must invoke\nGod's blessingful\nPresence\nAt least forty times a day.",
        source = "Sri Chinmoy",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca_9", "https://www.srichinmoylibrary.com/rp_3")
    ),
    ClubCard(
        title = "Newness",
        imageRes = "exer_18",
        description = "Week 18 · Daily Exercise",
        practice = "Now I wish to say a few words about newness. I feel that your newness will save you from spiritual disaster and catastrophe. There are inner ways to feel newness, to have newness and to walk with newness. Again, on the outer plane there are two ways to increase newness, to feel the beauty of newness and to smell the fragrance of newness.\n\nFirst, no matter how many years you have been on the path, whether it is fifteen years or twenty-three years, from now on just forget about the years. You have to allow your sincerity to speak, once and for all. When you joined the path, how sincerely and soulfully, how self-givingly you joined! At that time eagerness was your true name, self-offering was your true name. But now the story has changed, it seems, completely. Those true names you don't have now. The names you have got now are false names. It is my ardent wish that all of you, without exception, should feel that you have just joined the path. Please feel that it is a matter of a week or two, not even a month, that you have been with us. As for years, they are out of question. If you can think and sincerely feel that you have joined the path very, very recently, then those sweet moments, divine moments and illumining inner cries will come back to the fore.\n\nThere is another way to feel newness. Every morning, as soon as you look at your eyes or your head or any part of your body, please try to see yourself as a flower, the flower that you love most. There are so many flowers on earth, and each individual, I am sure, has a special flower to appreciate. Each person will enjoy the beauty and fragrance of a particular flower. You know which flower you like best. Every morning, consciously make yourself feel and see that you are that very flower, the flower that you love most. As you know, a flower means beauty, purity and divinity. If you have beauty, if you have purity and if you have divinity, then you do not need anything else. The divine beauty, the divine purity and the divine divinity: these things are eternally new. So as soon as you think of yourself, please feel that you are the most beautiful flower, the flower that you cherish most.\n\nSuggested Exercise:\nIn the morning feel yourself as a most beautiful flower. During the day remember yourself as that flower 7 times at different hours.",
        poem = "A new moment\nIs\nA new golden opportunity.",
        source = "Sri Chinmoy — Seventy-Seven Thousand Service-Trees, part 36",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/st-35640")
    ),
    ClubCard(
        title = "Seeing the Master in others",
        imageRes = "exer_19",
        description = "Week 19 · Daily Exercise",
        practice = "There is only one way. If each disciple increases his or her love for the Master, then one day all the disciples will see the Master in one another. Now, as soon as you get angry with someone, you do not see me inside the other disciple. You see all the hostile forces in that person. As soon as you are angry with someone, do you see me there? No, you see all the hostile forces inside that person. The disciples should try to see inside others the living presence of the Master. … If one goes high, very high, others can not only see the Master inside that person, but they can see the person as the living Master.\n\nSuggested Exercise:\nTry to see the presence of Guru in every disciple that you meet.",
        poem = "I am under no obligation\nTo explain myself to others,\nBut it is my bounden duty\nTo see their God\nIn them,\nAs I see my own God\nIn myself.",
        source = "Sri Chinmoy — Not Every Day, But Every Moment",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/ned-14")
    ),
    ClubCard(
        title = "Conquering jealousy",
        imageRes = "exer_20",
        description = "Week 20 · Daily Exercise",
        practice = "The easiest way to conquer jealousy is to feel that your Master has a body and that body is composed of the disciples' aspiration. Each disciple must feel that I belong entirely to him. Each individual should feel that he or she belongs to me and is a limb of my body. My right hand cannot be jealous of my nose, even though the nose is not doing the same things that the hand does. The hand has to perform its duty, and the nose has to perform its duty. In the spiritual life, the disciple can conquer jealousy by becoming one with the Guru outwardly and inwardly. When a disciple becomes one with the Master outwardly and inwardly, he feels that he is nothing other than the direct representative of the Master. He feels his total oneness with the Master. So my disciples can easily overcome jealousy if they can stay in my all-loving boundless consciousness.\n\nSuggested Exercise:\nIn the morning and several times during the day, feel that your hands are Guru's hands, your body is Guru's body, you are totally one with Guru.",
        poem = "If we do not conquer\nThe jealousy-monster,\nGod-ecstasy will always remain\nA far cry.",
        source = "Sri Chinmoy — Three strangling sisters: fear, jealousy and insecurity",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/tss-15")
    ),
    ClubCard(
        title = "Increase your purity",
        imageRes = "exer_21",
        description = "Week 21 · Daily Exercise",
        practice = "One can increase one's purity by repeating a special word or mantra. There can be no better word than \"God\". One can repeat \"God\" while breathing in and out. While breathing in, you have to feel that at least seven breaths are coming inside each breath and offering you more life-energy. While breathing in, repeat \"God\", and inside the breath try to see God seven times. And then, after some time, try to see or feel God fourteen times. In this way, try to increase your purity by increasing your count.\n\nThere is also something else which I advise my students to do. Start repeating God's Name right from today. Today you try to repeat God's Name twenty times most soulfully, tomorrow thirty times, the next day forty times. In this way, you bring the number up to one hundred. Then you start descending: ninety, eighty, seventy, sixty, fifty, forty, thirty, twenty, until the circle is complete. When you try to increase the number, please use your imagination to feel that your purity is increasing. And when you decrease the number, at that time please feel that you are not decreasing the number; you are only assimilating the increased purity that you have felt. While going up, try to increase your purity, and while going down try to assimilate in your system the purity-force that you achieved by repeating God's Name.\n\nSuggested Exercise:\nRepeat \"God\" or \"Supreme\" twenty times, then daily go up to one hundred and then go back to twenty. This exercise takes 17 days to complete, do it after your morning meditation.",
        poem = "My heart's prayer-whisper to God:\n\"My Lord, do increase the fragrance\nOf my purity-heart-flower\nEvery day, every hour,\nEvery minute, every second.\"",
        source = "Sri Chinmoy — Flame-Waves, part 6",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/fw-123")
    ),
    ClubCard(
        title = "Protection",
        imageRes = "exer_22",
        description = "Week 22 · Daily Exercise",
        practice = "Question: Guru, is there any way we can protect ourselves when out in the street?\n\nSri Chinmoy: If you think of the Supreme or repeat His name, then you will have protection. If you are walking along the street, just repeat \"Supreme\" over and over again. The problem is that after you meditate in the morning you forget about the Supreme. But the moment you go out of your house, you have to feel that you are exposing yourself to world-ignorance. When you are in the midst of an undivine atmosphere, you have to be very careful. At that time there is only one remedy: repeat the name of the Supreme most soulfully. Then you will have protection.\n\nSuggested Exercise:\nRepeat the name of the Supreme when you go outside.",
        poem = "For protection,\nMore protection\nAnd infinitely more protection,\nEach human being\nMust pray to God.",
        source = "Sri Chinmoy",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Solve your problems",
        imageRes = "exer_23",
        description = "Week 23 · Daily Exercise",
        practice = "Do you want to make progress?\nIf so, then take each problem\nNot as a challenging\nBut as an encouraging friend of yours\nWho is helping you to arrive\nAt your ultimate Destination.\n\nTo a seeker, each problem is a challenge and an opportunity, provided we utilise the problem in a correct and divine way. What is the correct and divine way to tackle a problem? The correct way is to implore — as often as possible and as sincerely as possible — God's Grace to come to our rescue.\n\nSuggested Exercise:\nAccept each problem as your friend and implore God's Grace to solve it.",
        poem = "Spirituality\nTurns problems\nInto opportunities.",
        source = "Sri Chinmoy — Ten Thousand Flower-Flames, part 30",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/ff-2971", "https://www.srichinmoylibrary.com/pcg-22")
    ),
    ClubCard(
        title = "No insignificant disobedience",
        imageRes = "exer_24",
        description = "Week 24 · Daily Exercise",
        practice = "There is no such thing as insignificant disobedience. You have to write this down on the tablet of your heart. If you think, \"This is insignificant or that is insignificant,\" then the very thing which is most important in your life will come and appear right in front of your nose, but you will say, \"Oh, this is also not important.\" Then something more will come and something more after that. Gradually, gradually you will see that everything in your life you are taking lightly, while as a God-seeker and God-lover, you are becoming worse and worse.\n\nIf you count the number of times you were disobedient, even yesterday, you will be shocked to discover how many times you disobeyed not me, but the Supreme in yourself. I am his mouthpiece for this particular path, but the request or the command is not coming from me. It is coming from the Highest. Your highest and my highest are the same, only I know a little more than you do. That is why God has given me the painful or impossible task of telling you again and again and again what the Supreme expects of you.\n\nSuggested Exercise:\nTry to remain conscious during the day of any kind of disobedience. Repeat — or sing one of the songs — \"There is no such thing as negligible disobedience\" 7 times during the day.",
        poem = "Be careful!\nThe disobedience-force that today\nDoes not allow you to listen\nTo your Master's\nSo-called 'insignificant' requests,\nTomorrow will have the capacity\nTo inwardly take you\nThousands of miles away from him.",
        source = "Sri Chinmoy answers, part 14 · Seventy-Seven Thousand Service-Trees, part 3",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Having good thoughts",
        imageRes = "exer_25",
        description = "Week 25 · Daily Exercise",
        practice = "Meditation does not only mean to sit at one place with closed eyes. Meditation also means loving thought, pure thought, self-giving thought, in our daily life of aspiration.\n\nThe constant negation of wrong thoughts is most important. When positive thoughts come, feed them, feed them. \"I want to be an excellent seeker\" — feed that idea. But if wrong thoughts come, just starve them. By expanding your positive thoughts and destroying your negative thoughts, you will make the fastest progress. Each moment you are getting a thought, and that thought is ruling your life. If it is a bad thought, then that thought will ruin your inspiration, aspiration, everything. If it is a good thought, it will increase your aspiration and joy. Each moment try to observe what kind of thought is coming. If you see that it is a good thought, then increase and increase its beauty, purity and power. If it is a wrong thought, then do not wait for one second. Destroy it immediately.\n\nSuggested Exercise:\nConsciously try to have good thoughts during the day. If you notice a bad thought, force yourself to have a good thought. See at night if you were successful.",
        poem = "Each day observe\nHow many good thoughts you have\nThat inspire your life,\nAnd how many discouraging,\nUnaspiring and harmful thoughts\nYou allow to enter into your mind.\nThen record them\nIn your inner notebook.",
        source = "Ten Thousand Flower-Flames, part 64 · The Soul's Special Promise, part 2",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Overcome weaknesses",
        imageRes = "exer_26",
        description = "Week 26 · Daily Exercise",
        practice = "Every day think of yourself as a newly blossomed flower. Do not think of yesterday's flower. Do not think that you have now become stale and withered — no! Every morning think of yourself as the most beautiful flower. Then you have to feel that you did not create yourself. Somebody else created you. And who is that Somebody else? It is your highest Self, God. Again, who is taking care of you the entire day? The same Person who created you is taking care of you. And that same Person is telling you, \"Do not get stuck in the past — yesterday or the day before yesterday or the previous days. If you get stuck in the past, then you cannot make progress. Yesterday was fresh in its own capacities, in its reality and divinity. But today again has to be very fresh and full of life-energy. Do not bring yesterday into today's life or carry today's life into tomorrow's life.\"\n\nThat is why our weakness can be conquered only by increasing our love for God. The stronger our love for God, the sooner our weaknesses leave us. This is how we can increase our inner life-speed and our outer life-speed, which must go together. If there is no inner life-speed, then there can be no real outer life-speed.\n\nThere is only one way to conquer our weaknesses; there cannot be ten ways. You will see. You can meditate or run and say, \"I am doing this for God.\" True, everything you are doing for God; but God will see how long you maintain your highest capacity, your deepest capacity, your all-conquering capacity. Unfortunately, that capacity does not last for more than half an hour or an hour. So, our love of God is the only way to conquer our weaknesses.\n\nSuggested Exercise:\nFeel yourself as a newly blossomed flower that has been created by God and is being taken care of by God.",
        poem = "Our weakness can be conquered\nOnly by increasing\nOur love for God.",
        source = "Sri Chinmoy answers, part 23",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Self-Transformation",
        imageRes = "exer_27",
        description = "Week 27 · Daily Exercise",
        practice = "First we must accept imperfection as it is and then we must transform it. Transformation is nothing short of transcendence, self-transcendence.\n\nYou want to be ahead of the world. Who can prevent you? Just constantly repeat the mantra \"Self-transformation.\"\n\nSuggested Exercise:\nRepeat \"Self-transformation\" as a mantra 7 times a day for 1 minute.",
        poem = "My self-transformation\nMeans God-satisfaction\nIn the purest way.",
        source = "AUM — Vol. II-1, No. 10, 27 October 1974 · Ten Thousand Flower-Flames, part 46",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Take Others' Imperfections as Mine",
        imageRes = "exer_28",
        description = "Week 28 · Daily Exercise",
        practice = "Spiritual tolerance is nothing but the conscious feeling or awareness of one's oneness with others. I do not tolerate you because I feel that I am superior and I have capacity while you have none. With a spiritual person, it is not ego that comes to the fore. It is his identification with the other person's limitations.\n\nThere is another way to make the fastest progress: If you can take upon yourselves the imperfection, the so-called imperfection that you see in your colleagues, if you can say, \"This is my imperfection,\" then you are bound to make the fastest progress. If you see so and so is not working satisfactory, if you can take his weaknesses as your own, then I tell you, you are making the fastest progress. So first of all you are not trying to find faults with others – never, never, never. But if you see some faults that somebody has, take them, claim them as your own. Then while you are claiming somebody else's imperfection as your own, the Supreme will give you real joy, real joy.\n\nSuggested Exercise:\nAs soon as you notice some weakness in another person, feel it is your own imperfection.",
        poem = "To be truly happy\nYou must do two things:\nYou must overlook\nThe imperfection-evenings of others;\nYou must look over\nYour own imperfection-nights.",
        source = "AUM — Vol. II-6, No. 3, March 1980 · Madal Bal Talks, page 17",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/aum_3045")
    ),
    ClubCard(
        title = "Guru Thinks of Me",
        imageRes = "exer_29",
        description = "Week 29 · Daily Exercise",
        practice = "The disciples who make the fastest progress are those who think that I think of them more, infinitely more, than they think of me. If they think that I think of them only once in two months and they think of me every minute, every second of their lives, then they are fooling themselves. Nobody is thinking of me that much. But if somebody can feel that I think of him much more than he thinks of me, if not all the time, then he is not deceiving himself. Perhaps the mind does not allow you to feel that I am thinking of you at every moment. You think, \"He is now eating, he is not thinking of me. He is now running, he is not thinking of me.\" But if you feel that, \"He has many beings. His physical being may be running, but his inner being is thinking of me,\" then what you feel is absolutely true for each of those who have accepted me wholeheartedly, who are my real disciples. In your case, you are a real disciple of mine, and you also have one of my inner beings. Like that, all those who are my real disciples do have one. My physical mind may not be at all aware of what you are doing. I need not be aware; it is not necessary at all. If you can make yourself feel that I think of you infinitely more than you think of me, then your progress is bound to be the fastest.\n\nSuggested Exercise:\nRemember several times a day that Guru is thinking of me.",
        poem = "My Lord,\nDo you ever think of me?\nMy child,\nWhat else do I do?\nWhat else can I do?",
        source = "Obedience or oneness",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/oo-20")
    ),
    ClubCard(
        title = "Increase Enthusiasm",
        imageRes = "exer_30",
        description = "Week 30 · Daily Exercise",
        practice = "Take enthusiasm as something very, very sweet and imagine that you are enjoying that sweetness. Never take enthusiasm as something that you cannot enjoy or that is out of your reach. No, no! When you think of enthusiasm, use the word 'sweetness' instead of 'enthusiasm'. Either your heart will enjoy the sweetness, your mind will enjoy the sweetness, your vital will enjoy the sweetness or your body will enjoy the sweetness. You are bound to increase your enthusiasm if you replace the word 'enthusiasm' with 'sweetness'. While you are looking at a flower, if you feel that you are getting sweetness, then that sweetness will give you enthusiasm.\n\nHow to increase enthusiasm?\nAs soon as you get up early in the morning,\nRepeat fifty times:\n\"Enthusiasm, enthusiasm, enthusiasm, enthusiasm, enthusiasm!\"\nThen your mind will be surcharged\nWith enthusiasm,\nAnd your heart will be surcharged\nWith God-fulfilment\nIn God's own Way.\n\nSuggested Exercise:\nRepeat fifty times \"enthusiasm\" in the morning. During the day imagine enthusiasm as sweetness. Or sing the song a few times.",
        poem = "Today\nI shall live between\nMy heart's fast-increasing enthusiasm\nAnd my mind's fast-decreasing negativity.",
        source = "Sri Chinmoy answers, part 30 · Seventy-Seven Thousand Service-Trees, part 49",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca_1013", "https://www.srichinmoylibrary.com/st-48482")
    ),
    ClubCard(
        title = "Control Your Mind",
        imageRes = "exer_31",
        description = "Week 31 · Daily Exercise",
        practice = "Always try to control the mind. Try to see everything as an opportunity. If you are supposed to get up at six o'clock and for some reason you cannot get up, do not curse yourself. Only say, \"Is my world going to collapse? No.\" Absolutely in no way allow the mind to create frustration or disappointment. Whenever you get up — at ten, eleven or even two o'clock — feel that your body needed this rest desperately. You could not get up because your body demanded it. You can say that for two months you were on the Christmas trip and you are still suffering from tiredness.\n\nAlways think that you are not a lazy person. Whichever way you can convince the mind, that is the best way to keep yourself happy. First, control the mind. Otherwise, this mind will ruin your whole day. It will constantly remind you, \"Why could you not get up at six o'clock?\" So what if you could not get up on time for one day? Create every reasonable excuse: you were tired, you had a stomach upset or you had a headache. Then give some unreasonable reasons. In this way, you can shut the mind up. Otherwise, I see that many of you are allowing the mind to ruin your whole day.\n\nUnhappiness does not work. If you do not create happiness for yourself, nobody will do it for you. You have to create happiness for yourself by controlling the mind. Just tell the mind, \"You shut up! It is my life, not your life. Mind your own business. I will do whatever I want.\" This is the message you always have to tell the mind.\n\nIf you keep that kind of strength in your heart to control the mind, you will see that every day you will get happiness from what you do and from what you do not do. But once you surrender to the mind, then finished! The whole day you will feel miserable: why you could not do this, why you did that and so forth. It is between you and your heart. Your heart wanted you to do something, and you did it. Your heart did not want you to do something, and you did not do it.\n\nSuggested Exercise:\nWhenever something annoying happens in your life, immediately change the attitude of your mind and see something positive in it that makes you happy.",
        poem = "Change your attitude towards life!\nYou will see everything\nAs a necessary experience.",
        source = "The Canvas of Time, page 177-179",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Forgiveness and Protection",
        imageRes = "exer_32",
        description = "Week 32 · Daily Exercise",
        practice = "You have to pray for God's Protection. You cannot pray for twenty-four hours, but daily four or five times you can consciously pray for God's Protection. And while you are praying for protection, you have to simultaneously pray for forgiveness. Protection comes quickly if you pray for forgiveness. Suppose you have done something wrong, either today, yesterday or ten years ago. If you want protection from God, God will say, \"You want protection, but you have done a few things wrong. Have you asked Me for forgiveness?\" The best approach is to pray to God, \"Please forgive me for the things that I have done wrong, and even for the things that I am going to do wrong tomorrow.\" You have no control over the future. God may protect you today, but the next moment you may be tempted to do something wrong. If you ask for forgiveness first and then ask for protection, protection will come faster, plus it will be more effective.\n\nSuggested Exercise:\n4 or 5 times a day pray first for forgiveness and then for protection.",
        poem = "We pray to God\nOnly when we are caught by fear\nAnd anxiety.\nGod tells us that this is absolutely\nThe wrong way.\nHe says: \"My children, every day,\nEvery hour, if not every minute,\nYou all must pray to Me for Protection,\nProtection and Protection.\"",
        source = "Sri Chinmoy answers, part 33",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-1113")
    ),
    ClubCard(
        title = "Dealing with a Bad Mood",
        imageRes = "exer_33",
        description = "Week 33 · Daily Exercise",
        practice = "If somebody is not in a good consciousness, just try to keep your own mood high. If that person is pulling you down, try to pull that person up with your own aspiration. You make the effort. Your own aspiration is there, or you have some peace. This peace will try to enter into that person. If you have a limited amount of peace, you will keep for yourself the amount that you need. But if you have more than you need, and that other person is angry, it means he is lacking in peace; peace-money he needs badly. If you are generous, you can easily give him some of your inner wealth. But if you have only the amount you badly need, then how can you give? You can't. So first you have to increase the power of peace in your own life and then only can you give to the other person. Otherwise, you will be totally lost, because with greatest difficulty you are preserving a certain amount of peace that you yourself need.\n\nSo, increase your own aspiration and peace; then you can easily share with a person who is extremely angry. But when you give to him, you have to do it secretly. Outwardly if you tell him that he needs peace, he will be furious. Only secretly, like a divine thief, enter inside his heart and mind and offer him peace. Go and enter into the mind-room or the vital-room of the person and put peace there. Then the problem will be solved.\n\nSuggested Exercise:\nKeep our own consciousness high, feel peace in yourself, then secretly share your peace with the person that is angry or in a bad mood.",
        poem = "If you are sleeplessly\nGod-hungry,\nThen when will you have the time\nTo be angry?",
        source = "Self-discovery and world-mastery",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sdw-3")
    ),
    ClubCard(
        title = "Conquer unconscious disobedience",
        imageRes = "exer_34",
        description = "Week 34 · Daily Exercise",
        practice = "When you make a serious mistake, conscious or unconscious, immediately you have to cry for forgiveness. If you do not ask the Supreme for forgiveness, then the hostile or negative forces will increase and increase the power of your crime until it becomes an inner cancer and destroys your whole system. Then your own wrong qualities will intensify and become worse and take the form of arrogance, false pride, callousness and carelessness. So with your aspiration, your prayer-life, your meditation, your dedication-life and your oneness-life with God's Will, you have to ask God to forgive you for all your mistakes, conscious and unconscious.\n\nIf you can repeat from morn to eve,\n\"My Lord Supreme,\nI want to please You\nIn Your own Way,\"\nThen you cannot\nUnconsciously disobey God.\n\nSuggested Exercise:\nRepeat the poem at 7 different times a day.",
        poem = "My Lord Supreme,\nHow can I avoid\nDisobeying You unconsciously?\n\"My child,\nIf you have constant eagerness\nTo please Me in My own Way,\nThen automatically\nUnconscious disobedience\nWill disappear.\"",
        source = "Khama Karo · Twenty-Seven Thousand Aspiration-Plants, part 94",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/kk-2", "https://www.srichinmoylibrary.com/ap-9311")
    ),
    ClubCard(
        title = "Good actions",
        imageRes = "exer_35",
        description = "Week 35 · Daily Exercise",
        practice = "If you think of the good things that you have done in the inner world and in the outer world, unconditionally, then you can increase your inner oneness with your Master.\n\nBy remembering the good things that the Master has done for you and you have done for the Master, you can increase your inner oneness.\n\nEvery day you have to ask yourself how many good things you have consciously done and how many bad things you have consciously done. Unconscious things you do not know, but conscious things you do know. Try to decrease the things that you are doing wrong in various fields and try to increase the good things that you are doing. By taking the side of the good actions, you will be able to increase all your divine qualities. You be the judge. You be the teacher; you be the student. This is the way each individual can make fast, faster, fastest progress.\n\nSuggested Exercise:\nDuring the day, consciously do good things. In the evening, give yourself marks.",
        poem = "No matter how many bad things\nYou have done over the years,\nIf you have done even ten good things,\nThen all is not lost.\nWhen you are depressed or assailed by doubt,\nThink of these good things,\nFor they have tremendous power\nAnd can give you the strength\nTo overcome your inner enemies.",
        source = "My Heart-Door I Have Kept Wide Open · Sri Chinmoy answers, part 20",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/hdw-42", "https://www.srichinmoylibrary.com/sca-723")
    ),
    ClubCard(
        title = "Claim Guru as my own",
        imageRes = "exer_36",
        description = "Week 36 · Daily Exercise",
        practice = "When I say to claim me as your own, very own, this can be done only by repeating, \"I have become my Guru's chosen instrument. Therefore, I can claim my Guru as my own, very own.\" Claim me, claim me, claim me; then the very thing that you are saying becomes real. Otherwise, one moment you will try to think and the next moment you will try to feel, and you will never achieve anything. But if you can say, \"I have become my Guru's chosen instrument. Therefore, I can claim him as my own, very own,\" then you can discard all the dirty, filthy blankets — fear, doubt, anxieties, worries, depression and frustration — that you have unnecessarily put on your back.\n\nThis is the only way: by claiming and becoming.\n\nSuggested Exercise:\nRepeat \"I have become my Guru's chosen instrument. Therefore, I can claim my Guru as my own, very own.\"",
        poem = "God claims me\nAs His own, very own.\nAlas, when will I\nBe able to claim\nGod as my own, very own?\nWhen?",
        source = "Sri Chinmoy answers, part 1",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-12")
    ),
    ClubCard(
        title = "Develop inner hunger",
        imageRes = "exer_37",
        description = "Week 37 · Daily Exercise",
        practice = "If you do not have the hunger, God does not have the willingness or eagerness to do the needful. You have to develop the hunger. Then only you will appreciate when God gives you light, peace and bliss. Your hunger you have to show. God also creates hunger; that philosophy is true, true. But on your part, you have to play a conscious role in developing your hunger and in maintaining your hunger.\n\nWhat is most important is to try to develop a genuine hunger for God's Love, God's Compassion and God's Blessings. There are two ways to increase one's inner hunger. One way is to cry to God like a helpless child crying for his mother. The other way is to offer up one's actions to God while keeping a cheerful attitude. With both these ways the seeker can make real inner progress.\n\nSuggested Exercise:\nDo both — cry in the morning for God's Love and Compassion, then offer your actions during the day consciously to God.",
        poem = "Our self-giving\nIs our true inner life —\nOur inner hunger for truth,\nDelight, beauty and perfection.",
        source = "Flaming Wings, page 153 · World-Destruction: Never, Impossible!, part 2",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/wdn-43")
    ),
    ClubCard(
        title = "Establish harmony",
        imageRes = "exer_38",
        description = "Week 38 · Daily Exercise",
        practice = "Lack of harmony comes when I feel that I know how to do something better than you. Lack of harmony is the song and dance of superiority. Because everybody feels superior, disharmony at every moment is entering into our lives. But what is this feeling of superiority if not a feeling of inferiority expressed in a clever way? … Even if we know perfectly well that so-and-so is absolutely wrong, we have to be wise and remain silent. Eventually, the other person will see the light. But if we are all the time fighting and quarrelling, we will only destroy our subtle nerves, which are needed to expedite our spiritual journey. So if we use our wisdom, automatically self-effacement comes. Self-effacement is the easiest and the most effective way to establish harmony. One thing we can do is practise japa, repeating, \"Self-effacement, self-effacement, self-effacement.\" If we do this japa, we walk on pavement that is sunlit, and we reach our destination.\n\nSuggested Exercise:\nPractise to remain silent if you feel someone else is wrong.\nRepeat \"self-effacement\" as a mantra several times a day.",
        poem = "If yours is a self-effacing life,\nThen you will undoubtedly\nBe the possessor\nOf God's supreme Pride.",
        source = "Sri Chinmoy answers, part 8",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca_345")
    ),
    ClubCard(
        title = "Renew our inspiration",
        imageRes = "exer_39",
        description = "Week 39 · Daily Exercise",
        practice = "Your mind has to surrender to your heart. At every moment the heart is seeing a beautiful flower, whereas the mind is seeing a dry, dead tree. When you use the mind, you see a dead tree right in front of you, but when you use the heart, you see a most beautiful garden. Every time you meditate, imagine a garden with beautiful flowers. First imagine it right in front of you, and then try to imagine it inside your heart. In that way, the beauty and fragrance of the garden are bound to inspire you and make you feel that you are receiving something most precious.\n\nAgain, as I said before, I may be looking at a tree and thinking of pizza, and then I will not get any inspiration. Or I may be inside a beautiful garden, but thinking of somebody or something else. When we have a Master, definitely the Master is the greatest source of inspiration, but then we have to take full advantage of that inspiration. If I am in a garden, I have to take full advantage of the beauty and fragrance of the garden. If right in front of us is the most inspiring object or person, then we have to accept from him what we need. Otherwise, we may be facing someone or something special but thinking of something else. Our thinking-power is infinitely stronger than our eyesight. We can look at one person and think of somebody else, fooling so many people.\n\nSuggested Exercise:\nImagine a flower-garden in your heart; think of Guru, read a book or watch a video of Guru.",
        poem = "He who cries sincerely\nFor a flower-heart\nReceives a flower-garden\nFrom God's own Heart.",
        source = "Sri Chinmoy answers, part 32 · Sri Chinmoy answers, part 9",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-1095", "https://www.srichinmoylibrary.com/sca-357")
    ),
    ClubCard(
        title = "How to know God's Will",
        imageRes = "exer_40",
        description = "Week 40 · Daily Exercise",
        practice = "Even if we are happy and want to do the right thing, how can we know what the right thing is? We know that perfection comes from listening to the Will of the Supreme, but how can we know whether a message is coming from the Supreme or from a lower source? One way is to meditate well for long hours. I am not talking about meditating for two or three minutes or even for half an hour. We have to meditate for at least two hours at a stretch, without interruption. We have to meditate sincerely and devotedly with an utmost inner cry, as though a child were crying inside our heart. If our meditation is sublime, we are bound to get the correct message from Above.\n\nOur meditation has to be one-pointed. It cannot be the kind of meditation in which the mind is one-pointed one moment and the next moment it is roaming in a wild forest — thinking of our friends or what we had for breakfast. If a single thought enters through the mind's door, it is like a nail being hammered into the wall of our meditation. If there are no thoughts, then there is no hammer, no nail, nothing — just peace. Unfortunately, this kind of meditation is extremely difficult to have.\n\nBesides one-pointed meditation, there is another process by which we can know God's Will. We can pray to God to give us the capacity to make constant surrender — not one-second surrender or five-minute surrender, but constant, unconditional surrender to His Will. We can say, \"Lord, give me the capacity to surrender to Your Will. I want to do something good here on earth. If I fail, then I will take the results cheerfully. And if I succeed, I know that it will be only because Your Capacity has acted in and through me.\" If we can have this kind of surrendered or detached attitude in everything that we do, then God's Will will be able to act in and through us.\n\nA third way of knowing God's Will is to have an absolutely childlike consciousness at every moment. … If one has a childlike consciousness, one can approach the Supreme directly. A child is not afraid of his father no matter how much of a big shot the father is. The father may be the boss of a large factory with many workers under him. But the child does not have to go through the workers in order to see the father; he just runs to his father, and the father stops what he is doing and puts the child on his lap.\n\nI have mentioned three ways of knowing God's Will. One is through profound, deep meditation for many hours, another is through the cheerful surrender of your own existence, and the third is by having an absolutely childlike consciousness. Each of these ways is easy, provided we want to run very fast and are determined to complete the race. If a seeker has the adamantine will to become a perfect disciple, eventually he will succeed.\n\nSuggested Exercise:\nTry all 3 methods to find out God's Will for you: meditate long hours, pray for constant surrender, try to be in a childlike consciousness.",
        poem = "How can I know\nWhat God's Will is?\nI can easily know\nWhat God's Will is\nJust by shedding ceaseless tears\nAt the Feet of God.",
        source = "Sri Chinmoy answers, part 6",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca_6")
    ),
    ClubCard(
        title = "Remain in the heart",
        imageRes = "exer_41",
        description = "Week 41 · Daily Exercise",
        practice = "The Yogi in me, the spiritual Master in me, will always remain a child. I wish to tell you the supreme Truth that God is an Eternal Child. And he who has realised God is also an Eternal Child. I am not God, far from it! But I have realised Him. I have realised that Old Man who is eternally young, so that is why I am also eternally young. Outwardly, you will see that my hair has gone; my strength has gone. This is in the physical.\n\nBut my inner strength, which is eternal strength, will always remain, and that inner strength makes me an eternal child. So, whenever I write something or do something, it is the Divine Child, the Eternal Child in me that becomes truly manifested for you.\n\n(Sri Chinmoy made the following comment after successfully jumping up onto a 30-inch platform from a standing position.)\n\nThe inflexibility of the mind surrenders to the heart of a child. Only a seven-year-old child constantly jumps and jumps, upward and forward. Our childhood memories always give us joy. If we can consciously bring back our childhood memories, then we will be flooded with newness and hope. This is my philosophy: to remain always in the heart. Age is in the mind. With determination we can conquer the age barrier and go back to our childlike heart where hope is blossoming at every moment. So, remain in the heart. If you can remain in the heart, then you can act like a child and there will be no end to your progress. The old age bondage-limitations will return to the childhood freedom-dreams.\n\nSuggested Exercise:\nRemember every morning some incidents of your childhood that make you feel childlike and happy.",
        poem = "My Lord, do bless me\nWith the capacity to remember\nMy childhood sweetness-dreams.",
        source = "The Canvas of Time, pages 17 and 40",
        sourceUrls = listOf()
    ),
    ClubCard(
        title = "Develop will-power",
        imageRes = "exer_42",
        description = "Week 42 · Daily Exercise",
        practice = "Real will-power we get directly from the soul, here within, and this soul's will-power we all truly need. If we do not have the power from within, the soul's power, we will not succeed in achieving anything in the spiritual life. In the outer life also it is of great importance if we can bring to the fore the soul's will-power, soul-power. Now, how can we do it? How can we develop it? How can we cultivate this will-power?\n\nThe best way to develop will-power is through union with God's Will. Daily there may be many unpleasant happenings in your life. If you can accept them cheerfully, then you can increase your will-power. Again, you can increase your will-power by not being affected by the results of your actions. If something takes place, always try to see the positive side of the story. Suppose you are walking along the street and somebody snatches away your wallet. With your determination you will try to chase him, which is absolutely right on the outer plane. But at the same time, on the inner plane you can offer your gratitude to God that this thief has only snatched away your money, whereas he could have pushed you into the path of a car or stabbed you. If you can always offer this cheerful attitude, then you will develop will-power. You tell God, \"Because of Your Love and Compassion for me, only this much has happened. It could have been infinitely worse.\"\n\nSuggested Exercise:\nAccept everything that is happening to you as God's Will. Whatever happens, see the positive side of it.",
        poem = "If you want to develop\nAdamantine will-power,\nThen you must not foster ill will\nTowards any human being.",
        source = "Earth's Cry Meets Heaven's Smile, part 2 · Truth's Fountain-Melody",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/ech-172", "https://www.srichinmoylibrary.com/tfm-28")
    ),
    ClubCard(
        title = "How to deal with our “enemies”",
        imageRes = "exer_43",
        description = "Week 43 · Daily Exercise",
        practice = "My Lord,\nIf I dislike someone vehemently,\nWhat is the best way to deal with\nThat person?\n\n\"My child,\nThere is not just one,\nBut there are many ways\nTo deal with that person:\n\n\"First,\nDo not express\nYour volcanic anger.\n\n\"Second,\nThink and feel\nThat you have the capacity\nTo mould and shape that person\nInto a perfectly lovely human being.\n\n\"Third,\nDiscard all your preconceived ideas\nAnd judgements about the person,\nFor if you cherish hostile attitudes\nTowards any person,\nThen your own hostility\nWill devour you.\n\n\"Next,\nJust imagine that right now\nYour so-called enemy is having\nNice thoughts about you.\nNot only that,\nTo your wide surprise, your enemy\nIs speaking highly of you\nTo others.\n\n\"Finally,\nAsk your mind to be a peace-maker.\nAsk your heart to be a peace-lover.\nAsk yourself to be a peace-observer\nHere and everywhere\nIn the Eternal Now.\"\n\nSuggested Exercise:\nMake a list of your personal \"enemies\" and follow Guru's guidelines for each one.",
        poem = "Our love of God\nMust devour\nOur dislike of mankind.",
        source = "Morning Prayers. Poems on War",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/mpw-18")
    ),
    ClubCard(
        title = "Strengthen the subtle nerves",
        imageRes = "exer_44",
        description = "Week 44 · Daily Exercise",
        practice = "When we talk unnecessarily it weakens us; it weakens our subtle nerves. Then at the time of our real meditation we won't be able to meditate well.\n\nMeditation will strengthen the nerves. We have 86,000 subtle nerves. When the subtle nerves become strong, you do not need seven or eight hours of sleep. But right now, for my disciples, seven hours is good.\n\nSometimes our subtle nerves are weak, so we have to strengthen them. When you meditate, for a few minutes, say four or five minutes, consciously breathe in and out, inhale and exhale, very, very quietly. This is one way we can strengthen our subtle nerves. There are other ways, but this is the easiest way, the most effective way: to sit properly and breathe in and out as quietly as possible. This will help the subtle nerves become strong.\n\nSuggested Exercise:\nDo this slow and deep inhaling and exhaling 5 times a day for 5 minutes.",
        poem = "Each desire-cry weakens our subtle nerves.\nEach aspiration-cry strengthens\nOur subtle nerves.\nEach gratitude-cry and each gratitude-smile\nLiberates our subtle nerves.",
        source = "The Height of Silence and the Might of Sound · Sri Chinmoy answers, parts 19 and 17",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/hs-24", "https://www.srichinmoylibrary.com/sca-682", "https://www.srichinmoylibrary.com/sca-622")
    ),
    ClubCard(
        title = "Develop oneness",
        imageRes = "exer_45",
        description = "Week 45 · Daily Exercise",
        practice = "Oneness-food gives me the most joy. Oneness, your conscious oneness with me and with my existence, gives me the most joy. Conscious oneness-food is not the food that you prepare for me outwardly; it is what you are to me. If you can feel that what you are to me is conscious oneness, then you will know that you are giving me the utmost joy. Your conscious oneness with me is the best food that you can give me.\n\nOneness, oneness, oneness! If we think of oneness before we do something, if we can maintain this feeling of oneness while we are acting and also at the end of our action, then there will always be peace. From the beginning to the end, we have to sing the song of oneness.\n\nSuggested Exercise:\nWhenever you interact with somebody, feel that the most important thing is your oneness — oneness with the other person, oneness with Guru's Will.",
        poem = "If you do not take exercise\nTo develop your oneness-muscle,\nWho can and who will do it for you?",
        source = "Perfection in the Head-World · Lifting Up the World with a Oneness-Heart",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/phw-17", "https://www.srichinmoylibrary.com/luw-4")
    ),
    ClubCard(
        title = "Overcome insecurity",
        imageRes = "exer_46",
        description = "Week 46 · Daily Exercise",
        practice = "Insecurity comes when we divide ourselves from others and feel that others are superior to us or stronger than we are. But if we can have a childlike heart and feel our oneness with others, then we can never be insecure. A boy of five or six is not insecure when he sees how strong his father is. No, the boy feels that his father's strength is all his. If his father buys a brand new car, the boy tells the world, \"This is my car.\" He has identified himself with his father to such an extent that he does not hesitate to claim his father's car as his own. His father will not say, \"You fool, is it your car?\" On the contrary, the father is so proud that the child is claiming the father's possession as his own. Similarly, if we claim God as our own, very own, He will give us His Infinity, His Immortality, His All. But, alas, we do not claim Him; we simply try to get one drop of nectar-delight from Him and then we separate ourselves. That is why we are insecure.\n\nFrom now on during your prayer and meditation, please try to offer yourself to God as His instrument, and do not try to get God as your instrument. When you make God your instrument, you will not know how to play correctly; today you will play God the instrument and tomorrow you will play ignorance the instrument. But if you are the instrument, then God will play perfectly in His own divine way. If you can make yourself a truly surrendered instrument, then there can be no insecurity in your heart.\n\nSuggested Exercise:\nClaim God as your own and feel you are God's instrument in whatever you do.",
        poem = "Insecurity,\nYou are the main barrier\nI have to conquer\nIn order to make the fastest progress\nIn my conscious aspiration-life.",
        source = "Sri Chinmoy answers, part 10 · Canada Aspires, Canada Receives, Canada Achieves, part 1",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-394", "https://www.srichinmoylibrary.com/ca-41")
    ),
    ClubCard(
        title = "I am of God and I am for God",
        imageRes = "exer_47",
        description = "Week 47 · Daily Exercise",
        practice = "The two worst negative thoughts:\nI am not of God;\nGod does not care for me.\nThe two best positive thoughts:\nI am eternally of God;\nI am unconditionally for God\nAnd God alone.\n\nJust by ceaselessly repeating,\n\"I am of God and I am for God,\"\nI am marching fast, very fast\nTowards my golden future.\n\nSuggested Exercise:\nRepeat the poem 7 times, 7 times during the day.",
        poem = "I am hopeless,\nWorthless and useless\nUntil I sincerely feel\nThat I am of God\nAnd I am for God.",
        source = "Ten Thousand Flower-Flames, part 94 · Two God-Amusement-Rivals: My Heart-Song-Beauty and My Life-Dance-Fragrance, part 2",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/ff-9370", "https://www.srichinmoylibrary.com/gar-159")
    ),
    ClubCard(
        title = "How to reach our highest potential",
        imageRes = "exer_48",
        description = "Week 48 · Daily Exercise",
        practice = "To reach our highest potential, we have to claim the Highest as our very own. If I am an ordinary subject and the king claims me as his own, the king will really inundate me with his love, concern, blessings, gratitude and pride. If I am the prince, I will have even more right to claim my father, the king, as my own. In exactly the same way, we should think of our relationship with God as the relationship between a prince and a king.\n\n…\n\nAlways think of yourself as a golden dream of the Supreme. Again, God wants that dream to be manifested as reality. For that, we have to offer ourselves to God. You, as a seeker, have done so many striking things. Make a list of all the good things that you have done. You will be surprised and say, \"How many good things I have done and how few bad things!\" When you make the comparison, you will laugh at your own stupidity for feeling that you are a useless seeker. You will be able to say, \"I have done this for my Guru, I have done that for my Guru.\"\n\n… To come back to your question, only think of how many good things you have done. Write them down and look at them, study them. Then you will say, \"My God, I was this, I was that! What is wrong with me now? Why have I created a self-styled mental fever?\"\n\nSuggested Exercise:\nMake a list of all the good things you have done for Guru, the Centre, the mission, other disciples etc.\nDaily go through the list to see the good qualities in yourself.",
        poem = "Try to see yourself as a seeker\nWith no deplorable past.\nIndulge not in the past,\nGood or bad.\nOnly run towards the golden future.",
        source = "Sri Chinmoy answers, part 30",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-1039")
    ),
    ClubCard(
        title = "Imagination against boredom",
        imageRes = "exer_49",
        description = "Week 49 · Daily Exercise",
        practice = "The human in me at every moment is bored. The divine in me will never be bored. The human in me sees everything as uninspiring, unchanging, unenthusiastic, unprogressive. Therefore, the human in me is bored. But the divine in me is never bored because the divine in me sees in everything, in every person, at every moment, not only a new possibility of hope but also a promise, and this promise comes from the divine Source: our Lord Beloved Supreme.\n\nQuestion: What should we do if we find ourselves becoming bored when we sit down to meditate and also just in our day-to-day life?\n\nSri Chinmoy: Use your imagination-power. Early in the morning, after you have meditated — not before your meditation — write down three absolutely new things that you have never done, you have never thought of. Then those three things will give you inspiration or a kind of challenge. It will create a sensation in your mind or in your being to do them. Meditate first. Many people do not meditate early in the morning, even though I have been begging and begging them. It is a very sad experience. So first things first. In the morning, meditate. After the meditation, use your imagination-power. Just write down, \"Three things today I will try. I will make a fresh attempt.\"\n\nI am not saying that you have to accomplish these things in one day, no. It may take a few days or even longer to accomplish them. But you can make a start. Life is not boring to one who believes in adventure. Adventure does not mean that you have to climb up the tallest mountain. To allow new ideas, fresh ideas, healthy ideas to enter into your mind — that is adventure. And then you can work on them.\n\nSuggested Exercise:\nWrite down 3 new things that you are going to do in your life, even small ones, and then check your progress over the next days.",
        poem = "When I do not think of God,\nMy life immediately becomes\nBoring.",
        source = "Sri Chinmoy answers, parts 12 and 34",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-462", "https://www.srichinmoylibrary.com/sca-1124")
    ),
    ClubCard(
        title = "Inner voice and discrimination",
        imageRes = "exer_50",
        description = "Week 50 · Daily Exercise",
        practice = "When we receive a message from within, we have no time to think about where the message is coming from. It may be coming from the soul. Again, it may be coming from the heart, the mind or the vital. The message comes so quickly that you take it as your own discovery. You do not see that perhaps your mind is giving you this message and not your heart or your soul.\n\nSo you have to discriminate. You have received a message, and now you are claiming it as your own. Whether the message has come from the mind, the vital or the heart, you think that it is your own idea. If it is a negative thought, you have to feel that you have a knife or a gun or a sword in the form of thought. Then what will you do? Your heart will say, \"Throw it away. You do not need it. You do not have to kill anyone with your sword or with your gun.\" The mind will say, \"Keep it. In case somebody comes to kill you, you will be able to use it.\" But you have to know that the mind's way is not the right way. By looking at the negative side, already the mind has invited the wrong forces, the undivine forces, the destructive forces. We have to look only at the positive side, the pure side of life. As soon as a desire comes, we have to feel that it is a sword, a knife, a gun or an atom bomb, and we have to cast it out immediately.\n\nIn the spiritual life also your conscience will tell you what to do and what not to do. But in order to use your conscience as a guide, you have to be very careful. You have to remain calm and quiet; otherwise, your vital being will imitate the voice of your conscience and confuse you. It will make you feel that what you are doing is right even though it is wrong. You do not have to learn how to meditate in order to be calm and quiet for a few minutes. Many times when you are tired and exhausted, you just sit quietly. So while sitting quietly, try to hear the voice of your conscience. It will say either \"Yes!\" or \"No!\" Only two words it has: yes and no. You want to do something; if it says, \"Yes!\", then you can do it. If it says, \"No!\", then never do it. You should not argue with your conscience; you should listen to its voice.\n\nSuggested Exercise:\nPractise to listen to your conscience to see where an inner message is coming from. Be very calm and listen for a \"yes\" or \"no\".",
        poem = "If we do not develop\nThe power of discrimination,\nWe will not be able\nTo proceed successfully\nIn our spiritual life.",
        source = "Sri Chinmoy answers, part 30 · Flame-Waves, part 12",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/sca-1039", "https://www.srichinmoylibrary.com/fw-423")
    ),
    ClubCard(
        title = "The philosophy of the New Millennium",
        imageRes = "exer_51",
        description = "Week 51 · Daily Exercise",
        practice = "The philosophy for the New Millennium will be: do not see faults in anybody's life; do not see the faults in your own life. Only force yourself to see all the good things you have done, all the good things you are planning to do and all the good things that others have done. In the next millennium, the goal of philosophy will be only to see the light in oneself and the light in others. Then only will you be able to expedite the arrival of world-peace and world-oneness.\n\nSuggested Exercise:\nConcentrate only on the good things in your own life and in others' lives.",
        poem = "A devoted seeker\nTries to see the inner light\nIn the outer world.",
        source = "Philosophy: Wisdom-Chariot of the Mind",
        sourceUrls = listOf("https://www.srichinmoylibrary.com/pwc-16")
    ),
    ClubCard(
        title = "Gratitude is the master-key",
        imageRes = "exer_52",
        description = "Week 52 · Daily Exercise",
        practice = "Our whole difficulty in human life is that we cannot maintain our heart's gratitude-tears. In our daily life, in our multifarious activities, always we have to know that gratitude is sweeter than the sweetest. If we exercise our gratitude-power, there is not a single divine power that will not be operating in and through us. Gratitude is the master-key. You have here in the hotel a master-key. It can open up everything. Each individual has hundreds of keys. You do not have to think of humility, peace, poise, simplicity, sincerity, readiness, willingness, eagerness. All these keys our gratitude embodies. Our difficulty is we are not grateful to God. Even to live on earth one minute more, we are not grateful. So, gratitude is the master-key. In a word it has all the keys. Any door it can open. And that gratitude has to be sincere. Not to say, \"I am so grateful\" — you do not mean it, you are just using the word. No. If you mean something, you are inside that thing, then you are bound to be successful. In your life, everything, all the divine qualities, can be preserved by gratitude. Otherwise, one by one we shall lose them. And again, if we have other good qualities that do not function well, or they are not fed, gratitude feeds all our divine qualities. When they are nourished, properly nourished, we remain strong, become strong.\n\nSuggested Exercise:\nBe consciously grateful to God several times a day. Really feel gratitude, not only say \"I am grateful\".",
        poem = "My gratitude-heart\nIs the master key\nThat opens all the rooms\nOf my Lord's Heart-Palace.",
        source = "Flaming Wings, page 113",
        sourceUrls = listOf()
    ),
)

// Same rule as iOS clubExercises: cards whose description says "coming soon" are left out
val clubExercises: List<ClubCard> = clubCards.filter { !it.description.contains("coming soon") }
