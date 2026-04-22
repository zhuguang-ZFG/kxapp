package com.kvenjoy.kdraw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LoseCharsHandler implements c4.d {
    private static LoseCharsHandler _instance;
    private final List<Character> charsList = new ArrayList();
    private final List<String> wordsList = new ArrayList();

    private LoseCharsHandler() {
    }

    private void addLoseChar(String str) {
        List list;
        Object objValueOf;
        if (str.length() == 1) {
            char cCharAt = str.charAt(0);
            if (this.charsList.contains(Character.valueOf(cCharAt))) {
                return;
            }
            list = this.charsList;
            objValueOf = Character.valueOf(cCharAt);
        } else {
            if (this.wordsList.contains(str)) {
                return;
            }
            list = this.wordsList;
            objValueOf = str;
        }
        list.add(objValueOf);
    }

    public static LoseCharsHandler getInstance() {
        if (_instance == null) {
            _instance = new LoseCharsHandler();
        }
        return _instance;
    }

    public List<Character> getCharsList() {
        return this.charsList;
    }

    public List<String> getWordsList() {
        return this.wordsList;
    }

    public boolean hasLoseChars() {
        return !this.charsList.isEmpty();
    }

    @Override // c4.d
    public void onEvent(c4.a aVar) {
        if (aVar instanceof com.kvenjoy.drawsoft.lib.font.g) {
            com.kvenjoy.drawsoft.lib.font.g gVar = (com.kvenjoy.drawsoft.lib.font.g) aVar;
            if (gVar.getType().equals(com.kvenjoy.drawsoft.lib.font.g.f2530b)) {
                addLoseChar(gVar.f2531a);
            }
        }
    }

    public void startListen() {
        c4.b bVar = com.kvenjoy.drawsoft.lib.font.f.f;
        String str = com.kvenjoy.drawsoft.lib.font.g.f2530b;
        if (!bVar.hasEventListener(str)) {
            bVar.addEventListener(str, this);
        }
        this.charsList.clear();
        this.wordsList.clear();
    }

    public void stopListen() {
        com.kvenjoy.drawsoft.lib.font.f.f.removeEventListener(com.kvenjoy.drawsoft.lib.font.g.f2530b, this);
    }
}
