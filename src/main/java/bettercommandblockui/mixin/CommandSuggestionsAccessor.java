package bettercommandblockui.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(CommandSuggestions.class)
public interface CommandSuggestionsAccessor{

    @Accessor
    CommandSuggestions.SuggestionsList getSuggestions();

    @Accessor
    List<FormattedCharSequence> getCommandUsage();

    @Accessor
    Screen getScreen();

    @Accessor
    Font getFont();

    @Accessor
    EditBox getInput();

    @Accessor("currentParse")
    SuggestionBox.Result bcbui$getCurrentParse();

    @Accessor
    int getFillColor();

    @Accessor
    int getCommandUsageWidth();
}
