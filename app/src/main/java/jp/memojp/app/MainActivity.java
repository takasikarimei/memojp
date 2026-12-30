package jp.memojp.app;
import android.app.Activity; import android.os.Bundle; import android.view.View;
import android.widget.*; import android.graphics.Color;
import android.content.SharedPreferences;
public class MainActivity extends Activity {

  protected void onCreate(Bundle saved){ super.onCreate(saved);
    LinearLayout l=root(); l.addView(tv("メモ帳JP（自動保存）",28));
    final EditText e=et("メモを書いてね"); e.setGravity(48); e.setMinLines(12);
    final SharedPreferences p=getSharedPreferences("memo",MODE_PRIVATE);
    e.setText(p.getString("text","")); l.addView(e);
    Button c=btn("全部消す"); l.addView(c); setContentView(l);
    e.addTextChangedListener(new android.text.TextWatcher(){
      public void beforeTextChanged(CharSequence s,int a,int b,int c){}
      public void onTextChanged(CharSequence s,int a,int b,int c){
        p.edit().putString("text",s.toString()).apply(); }
      public void afterTextChanged(android.text.Editable s){} });
    c.setOnClickListener(v->{ new android.app.AlertDialog.Builder(this)
      .setMessage("メモを全部消しますか？")
      .setPositiveButton("消す",(d,w)->e.setText(""))
      .setNegativeButton("キャンセル",null).show(); });
  }

    LinearLayout root(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL);
      l.setPadding(48,64,48,48); l.setBackgroundColor(0xFF121212); return l; }
    TextView tv(String s,float sz){ TextView t=new TextView(this); t.setText(s); t.setTextSize(sz);
      t.setTextColor(0xFFFFFFFF); t.setPadding(0,16,0,16); return t; }
    EditText et(String hint){ EditText e=new EditText(this); e.setHint(hint);
      e.setHintTextColor(0xFF888888); e.setTextColor(0xFFFFFFFF); e.setTextSize(20); return e; }
    Button btn(String s){ Button b=new Button(this); b.setText(s); b.setTextSize(18); return b; }
    double num(EditText e){ try{ return Double.parseDouble(e.getText().toString().trim()); }catch(Exception ex){ return Double.NaN; } }

}
