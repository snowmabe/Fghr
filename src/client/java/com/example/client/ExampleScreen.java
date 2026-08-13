package com.example.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ExampleScreen extends Screen {
	
	public ExampleScreen() {
		super(Text.literal("Example Menu"));
	}
	
	@Override
	protected void init() {
		super.init();
	}
	
	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context);
		super.render(context, mouseX, mouseY, delta);
		context.drawCenteredTextWithShadow(this.textRenderer, "Example Menu", 
			this.width / 2, this.height / 2, 0xFFFFFF);
	}
	
	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}
