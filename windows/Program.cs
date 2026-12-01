using System.Diagnostics;
using System.Drawing;
using System.Windows.Forms;

namespace PerkuliahanPGSD;

internal static class Program
{
    private const string LmsUrl = "https://lms-empat-mata-kuliah-sd.sandrasewi260392.chatgpt.site/";

    [STAThread]
    private static void Main()
    {
        ApplicationConfiguration.Initialize();
        var window = new Form
        {
            Text = "Perkuliahan PGSD · Semester Ganjil 2026/2027",
            ClientSize = new Size(510, 260),
            MinimumSize = new Size(440, 290),
            StartPosition = FormStartPosition.CenterScreen,
            BackColor = Color.FromArgb(242, 249, 247),
            Font = new Font("Segoe UI", 11)
        };
        var title = new Label
        {
            Text = "Perkuliahan PGSD",
            AutoSize = true,
            Font = new Font("Segoe UI", 20, FontStyle.Bold),
            ForeColor = Color.FromArgb(18, 79, 91),
            Location = new Point(30, 28)
        };
        var subtitle = new Label
        {
            Text = "Semester Ganjil 2026/2027 · UMN Al-Washliyah",
            AutoSize = true,
            Location = new Point(32, 78),
            ForeColor = Color.FromArgb(45, 92, 97)
        };
        var info = new Label
        {
            Text = "Modul, tugas, dan nilai memakai LMS yang sama.\nMasuk dengan akun seperti biasa melalui browser.",
            AutoSize = true,
            Location = new Point(32, 112),
            ForeColor = Color.FromArgb(55, 75, 79)
        };
        var open = new Button
        {
            Text = "Buka LMS Perkuliahan PGSD",
            Location = new Point(32, 177),
            Size = new Size(280, 46),
            BackColor = Color.FromArgb(18, 105, 91),
            ForeColor = Color.White,
            FlatStyle = FlatStyle.Flat,
            UseVisualStyleBackColor = false
        };
        open.FlatAppearance.BorderSize = 0;
        open.Click += (_, _) =>
        {
            try { Process.Start(new ProcessStartInfo(LmsUrl) { UseShellExecute = true }); }
            catch (Exception error) { MessageBox.Show(window, error.Message, "Tidak dapat membuka LMS", MessageBoxButtons.OK, MessageBoxIcon.Error); }
        };
        window.Controls.AddRange(new Control[] { title, subtitle, info, open });
        Application.Run(window);
    }
}
