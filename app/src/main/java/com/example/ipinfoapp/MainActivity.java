package com.example.ipinfoapp;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;

import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // 本地网络信息控件
    private TextView tvNetworkType;
    private TextView tvWifiName;
    private TextView tvLocalIP;
    private TextView tvMacAddress;
    
    // 公网IP信息控件
    private TextView tvPublicIP;
    private TextView tvCountry;
    private TextView tvRegion;
    private TextView tvCity;
    private TextView tvISP;
    private TextView tvTimezone;
    private TextView tvLocation;
    
    // 技术信息控件
    private TextView tvIPVersion;
    private TextView tvASN;
    private TextView tvQueryTime;
    
    // 其他控件
    private MaterialButton btnRefresh;
    private MaterialButton btnDonate;
    private ProgressBar progressBar;
    
    private IPInfoService ipInfoService;
    private ClipboardManager clipboardManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化工具栏
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // 初始化剪贴板管理器
        clipboardManager = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        
        // 初始化视图
        initViews();
        
        // 设置点击复制功能
        setupCopyListeners();
        
        // 初始化服务
        ipInfoService = new IPInfoService();
        
        // 设置刷新按钮点击事件
        btnRefresh.setOnClickListener(v -> refreshAllInfo());
        
        // 设置打赏按钮点击事件
        btnDonate.setOnClickListener(v -> showDonateDialog());
        
        // 首次加载信息
        refreshAllInfo();
    }

    private void initViews() {
        // 本地网络信息
        tvNetworkType = findViewById(R.id.tvNetworkType);
        tvWifiName = findViewById(R.id.tvWifiName);
        tvLocalIP = findViewById(R.id.tvLocalIP);
        tvMacAddress = findViewById(R.id.tvMacAddress);
        
        // 公网IP信息
        tvPublicIP = findViewById(R.id.tvPublicIP);
        tvCountry = findViewById(R.id.tvCountry);
        tvRegion = findViewById(R.id.tvRegion);
        tvCity = findViewById(R.id.tvCity);
        tvISP = findViewById(R.id.tvISP);
        tvTimezone = findViewById(R.id.tvTimezone);
        tvLocation = findViewById(R.id.tvLocation);
        
        // 技术信息
        tvIPVersion = findViewById(R.id.tvIPVersion);
        tvASN = findViewById(R.id.tvASN);
        tvQueryTime = findViewById(R.id.tvQueryTime);
        
        // 其他控件
        btnRefresh = findViewById(R.id.btnRefresh);
        btnDonate = findViewById(R.id.btnDonate);
        progressBar = findViewById(R.id.progressBar);
    }

    private void setupCopyListeners() {
        // 本地网络信息 - 点击复制
        findViewById(R.id.itemNetworkType).setOnClickListener(v -> copyToClipboard("网络类型", tvNetworkType.getText().toString()));
        findViewById(R.id.itemWifiName).setOnClickListener(v -> copyToClipboard("WiFi名称", tvWifiName.getText().toString()));
        findViewById(R.id.itemLocalIP).setOnClickListener(v -> copyToClipboard("本地IP", tvLocalIP.getText().toString()));
        findViewById(R.id.itemMacAddress).setOnClickListener(v -> copyToClipboard("MAC地址", tvMacAddress.getText().toString()));
        
        // 公网IP信息 - 点击复制
        findViewById(R.id.itemPublicIP).setOnClickListener(v -> copyToClipboard("公网IP", tvPublicIP.getText().toString()));
        findViewById(R.id.itemCountry).setOnClickListener(v -> copyToClipboard("国家/地区", tvCountry.getText().toString()));
        findViewById(R.id.itemRegion).setOnClickListener(v -> copyToClipboard("省份", tvRegion.getText().toString()));
        findViewById(R.id.itemCity).setOnClickListener(v -> copyToClipboard("城市", tvCity.getText().toString()));
        findViewById(R.id.itemISP).setOnClickListener(v -> copyToClipboard("运营商", tvISP.getText().toString()));
        findViewById(R.id.itemTimezone).setOnClickListener(v -> copyToClipboard("时区", tvTimezone.getText().toString()));
        findViewById(R.id.itemLocation).setOnClickListener(v -> copyToClipboard("经纬度", tvLocation.getText().toString()));
        
        // 技术信息 - 点击复制
        findViewById(R.id.itemIPVersion).setOnClickListener(v -> copyToClipboard("IP版本", tvIPVersion.getText().toString()));
        findViewById(R.id.itemASN).setOnClickListener(v -> copyToClipboard("ASN", tvASN.getText().toString()));
        findViewById(R.id.itemQueryTime).setOnClickListener(v -> copyToClipboard("查询时间", tvQueryTime.getText().toString()));
    }

    private void copyToClipboard(String label, String text) {
        if (text == null || text.equals("--") || text.isEmpty()) {
            Toast.makeText(this, "暂无内容可复制", Toast.LENGTH_SHORT).show();
            return;
        }
        
        ClipData clip = ClipData.newPlainText(label, text);
        clipboardManager.setPrimaryClip(clip);
        Toast.makeText(this, "已复制: " + text, Toast.LENGTH_SHORT).show();
    }

    private void showDonateDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_donate);
        
        ImageView ivQrCode = dialog.findViewById(R.id.ivQrCode);
        
        // 长按保存图片
        ivQrCode.setOnLongClickListener(v -> {
            saveQrCodeToGallery();
            return true;
        });
        
        dialog.show();
    }

    private void saveQrCodeToGallery() {
        try {
            // 从资源获取收款码图片
            Drawable drawable = getResources().getDrawable(R.drawable.wechat_pay);
            Bitmap bitmap = Bitmap.createBitmap(
                drawable.getIntrinsicWidth(),
                drawable.getIntrinsicHeight(),
                Bitmap.Config.ARGB_8888
            );
            
            android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            
            // 保存到Pictures目录
            File picturesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            File imageFile = new File(picturesDir, "wechat_pay_qrcode.png");
            
            FileOutputStream fos = new FileOutputStream(imageFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
            
            Toast.makeText(this, "收款码已保存到: " + imageFile.getAbsolutePath(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "保存失败: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void refreshAllInfo() {
        // 显示进度条
        progressBar.setVisibility(View.VISIBLE);
        btnRefresh.setEnabled(false);
        
        // 更新本地网络信息
        updateLocalNetworkInfo();
        
        // 获取公网IP信息
        fetchPublicIPInfo();
    }

    private void updateLocalNetworkInfo() {
        // 获取网络类型
        String networkType = NetworkUtils.getNetworkType(this);
        tvNetworkType.setText(networkType);
        
        // 获取WiFi名称
        String wifiName = NetworkUtils.getWifiName(this);
        tvWifiName.setText(wifiName);
        
        // 获取本地IP
        String localIP = NetworkUtils.getLocalIPAddress(this);
        tvLocalIP.setText(localIP);
        
        // 获取MAC地址
        String macAddress = NetworkUtils.getMacAddress(this);
        tvMacAddress.setText(macAddress);
    }

    private void fetchPublicIPInfo() {
        if (!NetworkUtils.isNetworkConnected(this)) {
            showError("无网络连接，请检查网络设置");
            return;
        }
        
        ipInfoService.fetchIPInfo(new IPInfoService.IPInfoCallback() {
            @Override
            public void onSuccess(IPInfo ipInfo) {
                runOnUiThread(() -> {
                    // 更新公网IP信息
                    tvPublicIP.setText(ipInfo.getQuery() != null ? ipInfo.getQuery() : "--");
                    tvCountry.setText(ipInfo.getCountry() != null ? ipInfo.getCountry() : "--");
                    tvRegion.setText(ipInfo.getRegionName() != null ? ipInfo.getRegionName() : "--");
                    tvCity.setText(ipInfo.getCity() != null ? ipInfo.getCity() : "--");
                    tvISP.setText(ipInfo.getIsp() != null ? ipInfo.getIsp() : "--");
                    tvTimezone.setText(ipInfo.getTimezone() != null ? ipInfo.getTimezone() : "--");
                    tvLocation.setText(ipInfo.getFormattedLocation());
                    
                    // 更新技术信息
                    tvIPVersion.setText(ipInfo.getIPVersion());
                    tvASN.setText(ipInfo.getShortASN());
                    
                    // 更新查询时间
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                    tvQueryTime.setText(sdf.format(new Date()));
                    
                    // 隐藏进度条
                    progressBar.setVisibility(View.GONE);
                    btnRefresh.setEnabled(true);
                });
            }

            @Override
            public void onError(String errorMessage) {
                runOnUiThread(() -> showError(errorMessage));
            }
        });
    }

    private void showError(String message) {
        progressBar.setVisibility(View.GONE);
        btnRefresh.setEnabled(true);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ipInfoService != null) {
            ipInfoService.shutdown();
        }
    }
}
