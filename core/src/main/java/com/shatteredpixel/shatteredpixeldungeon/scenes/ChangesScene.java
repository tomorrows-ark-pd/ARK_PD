/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2021 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.scenes;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.TomorrowRogueNight;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.Archs;
import com.shatteredpixel.shatteredpixeldungeon.ui.ExitButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.StyledButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.ChangeInfo;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.v0_1_X_Changes;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.v0_2_X_Changes;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.v0_3_X_Changes;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.v0_4_X_Changes;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.v0_5_X_Changes;
import com.watabou.noosa.Camera;
import com.watabou.noosa.NinePatch;
import com.watabou.noosa.audio.Music;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.RectF;

import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.WndChanges;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.WndChangesTabbed;
import com.shatteredpixel.shatteredpixeldungeon.windows.IconTitle;
import com.watabou.noosa.Image;
import com.watabou.noosa.Scene;
import java.util.ArrayList;

public class ChangesScene extends PixelScene {
	
	public static int changesSelected = 0;

	private NinePatch rightPanel;
	private ScrollPane rightScroll;
	private IconTitle changeTitle;
	private RenderedTextBlock changeBody;
	
	@Override
	public void create() {
		super.create();

		RectF insets = getCommonInsets();

		if (Dungeon.depth == 5)
		{
			Music.INSTANCE.play(Assets.Music.BOSS, true);
		}
		else if (Dungeon.depth == 10)
		{
			Music.INSTANCE.play(Assets.Music.BOSS2, true);
		}
		else if (Dungeon.depth == 15)
		{
			if (Dungeon.hero.CharSkin== Hero.MUDROCK) 	Music.INSTANCE.play(Assets.Music.BOSS3_MUDROCKSP, true);
			else Music.INSTANCE.play(Assets.Music.BOSS3, true);
		}
		else if (Dungeon.depth == 20)
		{
			Music.INSTANCE.play(Assets.Music.BOSS4, true);
		}
		else if (Dungeon.depth == 25 || Dungeon.depth == 26)
		{
			Music.INSTANCE.play(Assets.Music.BOSS5, true);
		}
		else if (Dungeon.depth == 35)
		{
			if (Dungeon.extrastage_Gavial) Music.INSTANCE.play(Assets.Music.BOSS6_SARGON, true);
			else Music.INSTANCE.play(Assets.Music.BOSS6_SIESTA, true);
		}
		else if (Dungeon.depth == 40)
		{
			if (Dungeon.extrastage_Gavial) Music.INSTANCE.play(Assets.Music.BOSS6_SARGON2, true);
			else Music.INSTANCE.play(Assets.Music.BOSS6_SIESTA2, true);
		}
		else if (Dungeon.depth >= 1 && Dungeon.depth < 5)
		{
			Music.INSTANCE.play(Assets.Music.GAME, true);
		}
		else if (Dungeon.depth >= 6 && Dungeon.depth < 10)
		{
			Music.INSTANCE.play(Assets.Music.GAME2, true);
		}
		else if (Dungeon.depth >= 11 && Dungeon.depth < 15)
		{
			Music.INSTANCE.play(Assets.Music.GAME3, true);
		}
		else if (Dungeon.depth >= 16 && Dungeon.depth < 20)
		{
			Music.INSTANCE.play(Assets.Music.GAME4, true);
		}
		else if (Dungeon.depth >= 21 && Dungeon.depth < 25)
		{
			Music.INSTANCE.play(Assets.Music.GAME5, true);
		}
		else if (Dungeon.isInRhodes()) {
			Music.INSTANCE.play(Assets.Music.RHODOS, true);
		}
		else if (Dungeon.depth >= 31 && Dungeon.depth < 35) {
			if (Dungeon.extrastage_Gavial) Music.INSTANCE.play(Assets.Music.GAME6_SARGON1, true);
			else Music.INSTANCE.play(Assets.Music.GAME6_SIESTA, true);
		}
		else if (Dungeon.depth >= 36 && Dungeon.depth < 40) {
			if (Dungeon.extrastage_Gavial) Music.INSTANCE.play(Assets.Music.GAME6_SARGON2, true);
			else Music.INSTANCE.play(Assets.Music.GAME6_SIESTA2, true);
		}


		int w = Camera.main.width;
		int h = Camera.main.height;

		w -= insets.left + insets.right;
		h -= insets.top + insets.bottom;

		IconTitle title = new IconTitle(Icons.CHANGES.get(), Messages.get(this, "title"));
		title.setSize(200, 0);
		title.setPos(
				insets.left + (w - title.reqWidth()) / 2f,
				insets.top + (20 - title.height()) / 2f
		);
		align(title);
		add(title);

		ExitButton btnExit = new ExitButton();
		btnExit.setPos( insets.left + w - btnExit.width(), insets.top );
		add( btnExit );

		NinePatch panel = Chrome.get(Chrome.Type.TOAST);

		int pw = 135 + panel.marginLeft() + panel.marginRight() - 2;
		int ph = h - 36;

		//wide screens show the selected change in a second panel instead of a window
		if (h >= PixelScene.MIN_HEIGHT_FULL && w >= 300) {
			panel.size( pw, ph );
			panel.x = insets.left + (w - pw) / 2f - pw/2 - 1;
			panel.y = insets.top + 20;

			rightPanel = Chrome.get(Chrome.Type.TOAST);
			rightPanel.size( pw, ph );
			rightPanel.x = insets.left + (w - pw) / 2f + pw/2 + 1;
			rightPanel.y = insets.top + 20;
			add(rightPanel);

			rightScroll = new ScrollPane(new Component());
			add(rightScroll);
			rightScroll.setRect(
					rightPanel.x + rightPanel.marginLeft(),
					rightPanel.y + rightPanel.marginTop()-1,
					rightPanel.innerWidth() + 2,
					rightPanel.innerHeight() + 2);
			rightScroll.scrollTo(0, 0);

			changeTitle = new IconTitle(Icons.get(Icons.CHANGES), Messages.get(this, "right_title"));
			changeTitle.setPos(0, 1);
			changeTitle.setSize(pw, 20);
			rightScroll.content().add(changeTitle);

			String body = Messages.get(this, "right_body");

			changeBody = PixelScene.renderTextBlock(body, 6);
			changeBody.maxWidth(pw - panel.marginHor());
			changeBody.setPos(0, changeTitle.bottom()+2);
			rightScroll.content().add(changeBody);

		} else {
			panel.size( pw, ph );
			panel.x = insets.left + (w - pw) / 2f;
			panel.y = insets.top + 20;
		}
		align( panel );
		add( panel );
		
		final ArrayList<ChangeInfo> changeInfos = new ArrayList<>();
		
		switch (changesSelected){
			case 0: default:
				v0_5_X_Changes.addAllChanges(changeInfos);
				break;
			case 1:
				v0_4_X_Changes.addAllChanges(changeInfos);
				break;
			case 2:
				v0_3_X_Changes.addAllChanges(changeInfos);
				break;
			case 3:
				v0_2_X_Changes.addAllChanges(changeInfos);
				break;
			case 4:
				v0_1_X_Changes.addAllChanges(changeInfos);
		     	break;
		}

		ScrollPane list = new ScrollPane( new Component() ){

			@Override
			public void onClick(float x, float y) {
				for (ChangeInfo info : changeInfos){
					if (info.onClick( x, y )){
						return;
					}
				}
			}

		};
		add( list );

		Component content = list.content();
		content.clear();

		float posY = 0;
		float nextPosY = 0;
		boolean second = false;
		for (ChangeInfo info : changeInfos){
			if (info.major) {
				posY = nextPosY;
				second = false;
				info.setRect(0, posY, panel.innerWidth(), 0);
				content.add(info);
				posY = nextPosY = info.bottom();
			} else {
				if (!second){
					second = true;
					info.setRect(0, posY, panel.innerWidth()/2f, 0);
					content.add(info);
					nextPosY = info.bottom();
				} else {
					second = false;
					info.setRect(panel.innerWidth()/2f, posY, panel.innerWidth()/2f, 0);
					content.add(info);
					nextPosY = Math.max(info.bottom(), nextPosY);
					posY = nextPosY;
				}
			}
		}

		content.setSize( panel.innerWidth(), (int)Math.ceil(posY) );

		list.setRect(
				panel.x + panel.marginLeft(),
				panel.y + panel.marginTop() - 1,
				panel.innerWidth() + 2,
				panel.innerHeight() + 2);
		list.scrollTo(0, 0);

		float left = list.left()-4f;
		left = setupChangesSelectionButton(0, "v0.5", left, list.bottom(), 26);
		left = setupChangesSelectionButton(1, "v0.4", left, list.bottom(), 26);
		left = setupChangesSelectionButton(2, "v0.3", left, list.bottom(), 26);
		left = setupChangesSelectionButton(3, "v0.2", left, list.bottom(), 26);
		left = setupChangesSelectionButton(4, "v0.1", left, list.bottom(), 26);

		Archs archs = new Archs();
		archs.setSize( Camera.main.width, Camera.main.height );
		addToBack( archs );

		fadeIn();
	}

	private float setupChangesSelectionButton(int idx, String text, float left, float top, float width){
		StyledButton button = new StyledButton(Chrome.Type.GREY_BUTTON_TR, text){
			@Override
			protected void onClick() {
				super.onClick();
				if (changesSelected != idx) {
					changesSelected = idx;
					TomorrowRogueNight.seamlessResetScene();
				}
			}
		};
		if (changesSelected != idx) button.textColor( 0xBBBBBB );
		button.setRect(left, top, width, changesSelected == idx ? 19 : 15);
		addToBack(button);
		return button.right()+1;
	}

	private void updateChangesText(Image icon, String title, String... messages){
		if (changeTitle != null){
			changeTitle.icon(icon);
			changeTitle.label(title);
			changeTitle.setPos(changeTitle.left(), changeTitle.top());

			String message = "";
			for (int i = 0; i < messages.length; i++){
				message += messages[i];
				if (i != messages.length-1){
					message += "\n\n";
				}
			}
			changeBody.text(message);
			rightScroll.content().setSize(rightScroll.width(), changeBody.bottom()+2);
			rightScroll.setSize(rightScroll.width(), rightScroll.height());
			rightScroll.scrollTo(0, 0);

		} else {
			if (messages.length == 1) {
				addToFront(new WndChanges(icon, title, messages[0]));
			} else {
				addToFront(new WndChangesTabbed(icon, title, messages));
			}
		}
	}

	public static void showChangeInfo(Image icon, String title, String... messages){
		Scene s = TomorrowRogueNight.scene();
		if (s instanceof ChangesScene){
			((ChangesScene) s).updateChangesText(icon, title, messages);
			return;
		}
		if (messages.length == 1) {
			s.addToFront(new WndChanges(icon, title, messages[0]));
		} else {
			s.addToFront(new WndChangesTabbed(icon, title, messages));
		}
	}
	
	@Override
	protected void onBackPressed() {
		TomorrowRogueNight.switchNoFade(TitleScene.class);
	}

}
