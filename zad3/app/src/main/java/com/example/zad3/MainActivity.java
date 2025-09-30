import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Pobranie zasobu typu string
        String errorMessage = getResources().getString(R.string.error_message);

        // Wyświetlenie go w Toast
        Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show();
    }
}
