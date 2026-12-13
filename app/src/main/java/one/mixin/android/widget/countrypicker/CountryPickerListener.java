// free signals: https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.widget.countrypicker;

/**
 * Created by mukesh on 25/04/16.
 */
public interface CountryPickerListener {
  public void onSelectCountry(String name, String code, String dialCode, int flagDrawableResID);
}
