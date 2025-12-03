using MHike.Models;
using MHike.Services;
using Microsoft.Maui.Controls;

namespace MHike.Views;

public partial class EditHikePage : ContentPage
{
    private readonly Hike? _editing;

    public EditHikePage()
    {
        InitializeComponent();
        DifficultyPicker.SelectedIndex = 0;
    }

    public EditHikePage(Hike hike) : this()
    {
        _editing = hike;

        Title = "Edit hike";
        NameEntry.Text = hike.Name;
        LocationEntry.Text = hike.Location;
        LengthEntry.Text = hike.LengthKm.ToString();
        DescriptionEditor.Text = hike.Description;

        var index = DifficultyPicker.Items.IndexOf(hike.Difficulty);
        if (index >= 0)
            DifficultyPicker.SelectedIndex = index;
    }

    private async void OnSaveClicked(object sender, EventArgs e)
    {
        if (!double.TryParse(LengthEntry.Text, out var length))
        {
            await DisplayAlert("Error", "Length must be a number.", "OK");
            return;
        }

        var difficulty = DifficultyPicker.SelectedItem?.ToString() ?? "Easy";

        if (_editing is null)
        {
            var hike = new Hike
            {
                Name = NameEntry.Text ?? string.Empty,
                Location = LocationEntry.Text ?? string.Empty,
                LengthKm = length,
                Difficulty = difficulty,
                Description = DescriptionEditor.Text ?? string.Empty
            };
            HikeDataStore.Hikes.Add(hike);
        }
        else
        {
            _editing.Name = NameEntry.Text ?? string.Empty;
            _editing.Location = LocationEntry.Text ?? string.Empty;
            _editing.LengthKm = length;
            _editing.Difficulty = difficulty;
            _editing.Description = DescriptionEditor.Text ?? string.Empty;
        }

        await Navigation.PopAsync();
    }
}
