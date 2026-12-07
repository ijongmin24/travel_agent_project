
$(document).ready(function() {
    $('.banner-slider').slick({
        prevArrow: $('#slide1-prev'),
        nextArrow: $('#slide1-next'),
        slidesToShow: 1,
        slidesToScroll: 1,
        arrows: true,
        dots: true,
        autoplay: true,
        autoplaySpeed: 4000,
        infinite: true
    });
    $('.recommend-slider').slick({
        slidesToShow: 2,
        slidesToScroll: 1,
        arrows: true,
        prevArrow: $('#slide2-prev'),
        nextArrow: $('#slide2-next'),
        infinite: false
    });
});
