using System;
using System.Collections.Generic;
using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;

namespace asztaliAlkalmazas
{
    /// <summary>
    /// Interaction logic for AdatokWindow.xaml
    /// </summary>
    public partial class AdatokWindow : Window
    {
        public AdatokWindow(string username, string email)
        {
            InitializeComponent();

            profilName.Text = username;
            firstLetter.Text = username.Substring(0, 1).ToUpper();
            emailName.Text += email;
        }
    }
}
