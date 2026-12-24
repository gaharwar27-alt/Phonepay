package com.upay.prank

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(16, 12, 30)
    private val purple = Color.rgb(105, 55, 210)
    private val history = mutableListOf<String>()
    private lateinit var root: LinearLayout
    private lateinit var balance: TextView
    private var bank = "SBI"
    private fun dp(v:Int)= (v*resources.displayMetrics.density).toInt()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        home()
    }
    private fun text(s:String,size:Float,color:Int=Color.WHITE,bold:Boolean=false):TextView =
        TextView(this).apply { text=s; textSize=size; setTextColor(color); if(bold) setTypeface(null,Typeface.BOLD); gravity=Gravity.CENTER_VERTICAL }
    private fun button(s:String, action:()->Unit):Button = Button(this).apply {
        text=s; isAllCaps=false; setTextColor(Color.WHITE); backgroundTintList=android.content.res.ColorStateList.valueOf(purple)
        setOnClickListener { action() }
    }
    private fun card():LinearLayout = LinearLayout(this).apply {
        orientation=LinearLayout.VERTICAL; setPadding(dp(16),dp(12),dp(16),dp(12))
        background=android.graphics.drawable.GradientDrawable().apply { setColor(Color.rgb(36,27,58)); cornerRadius=dp(18).toFloat() }
    }
    private fun addGap(parent:LinearLayout,h:Int=10){ parent.addView(View(this),LinearLayout.LayoutParams(1,dp(h))) }
    private fun home() {
        root=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(18),dp(16),dp(18),dp(18)); setBackgroundColor(bg) }
        val scroll=ScrollView(this); scroll.addView(root); setContentView(scroll)
        root.addView(text("UPAY  •  PRANK",24f,Color.WHITE,true))
        root.addView(text("SIMULATION ONLY — NOT A REAL BANK APP",11f,0xFFFFC857.toInt(),true))
        addGap(root,18)
        val panel=card()
        panel.addView(text("AVAILABLE BALANCE",12f,0xFFBDB2D9.toInt(),true))
        balance=text("₹ 4,500.00",34f,Color.WHITE,true); panel.addView(balance)
        panel.addView(text("Fictional balance for entertainment",11f,0xFFFFC857.toInt()))
        addGap(root); root.addView(panel)
        addGap(root,14)
        root.addView(text("Choose bank",15f,Color.WHITE,true))
        val banks=Spinner(this)
        banks.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,listOf("SBI","Union Bank","Kotak Mahindra"))
        banks.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{
            override fun onNothingSelected(p0:AdapterView<*>?) {}
            override fun onItemSelected(p0:AdapterView<*>?,v:View?,pos:Int,id:Long){ bank=listOf("SBI","Union Bank","Kotak Mahindra")[pos] }
        }
        root.addView(banks)
        addGap(root,8)
        root.addView(button("Check balance (simulation)") { pinDialog() })
        addGap(root,8)
        root.addView(button("UPI Send (simulated)") { inputDialog("UPI ID / mobile number","Payment is not sent. This is a prank simulation.") })
        addGap(root,8)
        root.addView(button("Mobile Recharge (simulated)") { inputDialog("Mobile number","Recharge is not performed.") })
        addGap(root,8)
        root.addView(button("QR Scanner") { AlertDialog.Builder(this).setTitle("QR Scanner").setMessage("This build does not scan or initiate payments.").setPositiveButton("OK",null).show() })
        addGap(root,8)
        root.addView(button("Transaction History") { showHistory() })
        addGap(root,8)
        root.addView(button("Settings") { AlertDialog.Builder(this).setTitle("Settings").setMessage("UPay Prank • Simulation\\nBank: $bank\\nNo bank connection. No money is transferred.").setPositiveButton("OK",null).show() })
        addGap(root,18)
        root.addView(text("PRANK APP • NO REAL UPI / BANK CONNECTION",10f,0xFFFFC857.toInt(),true))
    }
    private fun pinDialog(){
        val box=EditText(this).apply { hint="Enter any 4-digit PIN"; inputType=2; setPadding(dp(16),dp(10),dp(16),dp(10)) }
        AlertDialog.Builder(this).setTitle("Security PIN • Simulation").setMessage("Any 4 digits will work in this fictional screen.").setView(box)
            .setPositiveButton("Continue"){_,_-> if(box.text.length==4) { balance.text="₹ 4,500.00"; Toast.makeText(this,"Simulated balance: ₹4,500",Toast.LENGTH_LONG).show() } else Toast.makeText(this,"Enter 4 digits",Toast.LENGTH_SHORT).show() }
            .setNegativeButton("Cancel",null).show()
    }
    private fun inputDialog(title:String,message:String){
        val field=EditText(this).apply { hint=title }
        AlertDialog.Builder(this).setTitle(title).setMessage(message).setView(field)
            .setPositiveButton("Continue"){_,_-> history.add("$title • ${field.text} • NOT PROCESSED"); Toast.makeText(this,"Simulation only — no transaction made",Toast.LENGTH_LONG).show() }
            .setNegativeButton("Cancel",null).show()
    }
    private fun showHistory(){
        val body=if(history.isEmpty()) "No simulated transactions yet." else history.joinToString("\\n\\n")
        AlertDialog.Builder(this).setTitle("Transaction History • Simulation").setMessage(body).setPositiveButton("Close",null).show()
    }
}
