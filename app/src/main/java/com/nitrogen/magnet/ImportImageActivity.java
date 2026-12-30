package com.nitrogen.magnet;

import androidx.appcompat.app.AppCompatActivity;

import com.nitrogen.magnet.customviews.MagnetActivity;

public class ImportImageActivity extends MagnetActivity {

    /*AppCompatTextView btnSave, btnChoose;
    SharedPreferences prefs;
    CropImageView cropImageView;

    String send = "", url;
    Handler h = new Handler();
    MagnetProgressDialog dialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_import_image);
        dialog = new MagnetProgressDialog(this);
        if (getIntent().getExtras() != null) {
            send = getIntent().getExtras().getString("send");
        }
        btnSave = findViewById(R.id.btn_save);
        btnChoose = findViewById(R.id.btn_choose);
        cropImageView = findViewById(R.id.cropImageView);
        *//*if (ContextCompat.checkSelfPermission(ImportImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(ImportImageActivity.this, new String[]{android.Manifest.permission.READ_EXTERNAL_STORAGE}, 203);
        } else {
            selectImage();
        }*//*
        btnChoose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(ImportImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(ImportImageActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 203);
                } else {
                    selectImage();
                }
            }
        });
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (bitmap != null) {
                    Bitmap cropped = cropImageView.getCroppedImage();
                    if (send.equals("0")) {
                        selectImg(cropped);
                    } else if (send.equals("1")) {
                        h.removeCallbacks(runUploader);
                        dialog.show();
                        h.postDelayed(runUploader, 500);
                    }
                    return;
                }
                Toast.makeText(ImportImageActivity.this, "لطفا یک عکس انتخاب کنید", Toast.LENGTH_SHORT).show();
            }
        });
        prefs = getSharedPreferences("account", MODE_PRIVATE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 203 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            selectImage();
        } else {
            Toast.makeText(this, "اجازه داده نشد", Toast.LENGTH_SHORT).show();
        }
    }

    private void selectImage() {
        Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(i, 203);
//        Intent i = new Intent(Intent.ACTION_VIEW);
//        i.setType("image/*");
//        startActivityForResult(Intent.createChooser(i, "انتخاب عکس"), 100);
    }

    Bitmap bitmap;
    String sImage;

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 203 && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] bytes = stream.toByteArray();
                sImage = Base64.encodeToString(bytes, Base64.DEFAULT);
//                imgProf.setImageBitmap(bitmap);
                cropImageView.setImageUriAsync(uri);
                Log.w("exception", "my msg: " + sImage);
            } catch (IOException e) {
//                throw new RuntimeException(e);
            }

        }
    }

    private void encodeImage() {
        Bitmap cropped = cropImageView.getCroppedImage();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        cropped.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] bytes = stream.toByteArray();
        sImage = Base64.encodeToString(bytes, Base64.DEFAULT);
    }

    private void decodeImage() {
        byte[] bytes = Base64.decode(sImage, Base64.DEFAULT);
        Bitmap bitmap1 = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
//        imgProf.setImageBitmap(bitmap1);

//        finish();
    }

    Runnable runUploader = new Runnable() {
        @Override
        public void run() {
            Bitmap cropped = cropImageView.getCroppedImage();
            Toast.makeText(ImportImageActivity.this, "file is uploading", Toast.LENGTH_SHORT).show();
//            uploadImg(cropped);
        }
    };
    String image = "";
    JSONObject object;

//    private void uploadImg(Bitmap bitmap) {
//        if (bitmap != null) {
//            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
//            image = Base64.encodeToString(byteArrayOutputStream.toByteArray(), Base64.DEFAULT);
//        }
//        try {
//            object = new JSONObject();
//            object.put("username", prefs.getString("username", ""));
//            object.put("password", prefs.getString("password", ""));
//            object.put("profile", image);
//        } catch (JSONException e) {
//            throw new RuntimeException(e);
//        }
//        String body = object.toString();
//        JsonObjectRequest request = new JsonObjectRequest(Request.Method.PUT,
//                url + "setprofile.php",
//                new JSONObject(),
//                new Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        try {
//                            if (response.getString("object").equals("uploaded")) {
//                                prefs.edit().putString("profile", image).apply();
//                                finish();
//                            }
//                        }catch(JSONException e){
////                          throw  new  RuntimeException(e);
//                            Log.e("exception" ,e.getMessage().toString());
//                        }
//                        dialog.show();
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Log.e("exception" , error.getMessage().toString());
//                        dialog.show();
//                    }
//                }){
//            @Override
//            public String getBodyContentType() {
//                return "application/json; charset=utf-8";
//            }
//
//            @Override
//            public byte[] getBody() {
//                return body.getBytes(StandardCharsets.UTF_8);
//            }
//        };
//        queue.add(request);
//    }

    private void selectImg(Bitmap bitmap) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            image = Base64.encodeToString(byteArrayOutputStream.toByteArray(), Base64.DEFAULT);
        }
        prefs.edit().putString("profile", image).apply();
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        h.removeCallbacks(runUploader);
    }

    @Override
    protected void onStop() {
        super.onStop();
        h.removeCallbacks(runUploader);
    }*/
}