using MHike.Models;
using MHike.Services;
using Microsoft.Maui.Controls;

namespace MHike;

public partial class MainPage : ContentPage
{
    public MainPage()
    {
        InitializeComponent();
        HikeList.ItemsSource = HikeDataStore.Hikes;
    }

    private async void OnAddHikeClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new Views.EditHikePage());
    }

    private async void OnHikeSelected(object sender, SelectionChangedEventArgs e)
    {
        if (e.CurrentSelection?.FirstOrDefault() is Hike hike)
        {
            ((CollectionView)sender).SelectedItem = null;
            await Navigation.PushAsync(new Views.HikeDetailPage(hike));
        }
    }
}
