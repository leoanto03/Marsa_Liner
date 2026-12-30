'use strict';

var app = angular.module('app', [ 'chart.js', 'ngAnimate', 'ngSanitize', 'ngStorage', 'ui.router', 'ui.bootstrap', 'oc.lazyLoad', 'ngDialog', 'smart-table', 'angular-loading-bar', 'ngHandsontable', 'validation', 'validation.rule', 'ui.select', 'autocomplete', 'angularTreeview', 'ngIdle', 'toaster', 'checklist-model', 'ngPatternRestrict', 'ngScrollbar', 'ngDraggable', 'ui.jq', 'ui.sortable', 'angular.chosen', 'ghiscoding.validation', 'pascalprecht.translate', 'ui.bootstrap.datetimepicker', 'ng-bs3-datepicker', 'textAngular', 'anguFixedHeaderTable', 'ngPrettyJson','notifications','scrollable-table','infinite-scroll' ]);

// === GLOBAL FIX: bootstrap-multiselect disableIfEmpty race (Chrome timing) ===
// Every screen inits multiselect with disableIfEmpty:true; a Chrome timer/scheduling
// change made the post-data rebuild run while the <select> was still empty, leaving
// the control permanently disabled. Force disableIfEmpty:false for every init app-wide.
app.run(function() {
    if (window.jQuery && jQuery.fn && jQuery.fn.multiselect) {
        var _multiselect = jQuery.fn.multiselect;
        jQuery.fn.multiselect = function(option) {
            if (option && typeof option === 'object') {
                option.disableIfEmpty = false;
            }
            return _multiselect.apply(this, arguments);
        };
        jQuery.extend(jQuery.fn.multiselect, _multiselect); // preserve .Constructor etc.
    }
});


app.config([ '$controllerProvider', '$compileProvider', '$filterProvider', '$provide', function($controllerProvider, $compileProvider, $filterProvider, $provide) {
    // lazy controller, directive and service
    app.controller = $controllerProvider.register;
    app.directive = $compileProvider.directive;
    app.filter = $filterProvider.register;
    app.factory = $provide.factory;
    app.service = $provide.service;
    app.constant = $provide.constant;
    app.value = $provide.value;
} ]);

app.config([ '$ocLazyLoadProvider', function($ocLazyLoadProvider) {
    // We configure ocLazyLoad to use the lib script.js as the async loader
    $ocLazyLoadProvider.config({
        debug : false,
        events : true
    });
} ]);

app.config([ '$translateProvider', function($translateProvider) {
    $translateProvider.useStaticFilesLoader({
        prefix : 'js/vendor/validation/',
        suffix : '.json'
    });

    // load English ('en') table on startup
    $translateProvider.preferredLanguage('en');
} ]);

app.config(function(ChartJsProvider) {
    // Configure all charts
    ChartJsProvider.setOptions({
        colours : [ '#97BBCD', '#949FB1', '#F7464A', '#46BFBD', '#FDB45C', '#949FB1', '#4D5360' ],
        responsive : true
    });
    // Configure all doughnut charts
    ChartJsProvider.setOptions('Doughnut', {
        animateScale : true
    });
});

app.run(function($rootScope){
    $rootScope.visibility=true;    
});

// config
app.config([ 'ngDialogProvider', function(ngDialogProvider) {
    ngDialogProvider.setDefaults({
        template : 'modalDialogId1',
        className : 'ngdialog-theme-default',
        plain : false,
        showClose : true,
        closeByDocument : true,
        closeByEscape : true,
        appendTo : false,
        preCloseCallback : function() {
            console.log('default pre-close callback');
        }
    });
} ]);

/////////////// vicky sankar chnages 


///

// config
app.config([ '$validationProvider', function($validationProvider) {

    var defaultMsg, expression;

    /**
     * Setup a default message for Url
     */
    defaultMsg = {
        url : {
            error : 'This is a error url given by user',
            success : 'It\'s Url'
        }
    };

    $validationProvider.setDefaultMsg(defaultMsg);

    /**
     * Setup a new Expression and default message In this example, we setup a IP
     * address Expression and default Message
     */
    expression = {
        ip : /^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$/
    };

    defaultMsg = {
        ip : {
            error : 'This isn\'t ip address',
            success : 'It\'s ip'
        }
    };

    $validationProvider.setExpression(expression).setDefaultMsg(defaultMsg);

    // two decimal
    $validationProvider.setDefaultMsg({
        twodecimalnumber : {
            error : 'Invalid Decimal',
            success : 'Valid Decimal'
        }
    }).setExpression({
        twodecimalnumber : /[0-9]+(\.[0-9][0-9]?)?/
    });

    // three decimal
    $validationProvider.setDefaultMsg({
        threedecimalnumber : {
            error : 'Invalid Decimal',
            success : 'Valid Decimal'
        }
    }).setExpression({
        threedecimalnumber : /[0-9]+(\.[0-9][0-9][0-9]?)?/
    });

    $validationProvider.setDefaultMsg({
        ip : {
            error : 'This no ip',
            success : 'this ip'
        }
    }).setExpression({
        ip : /^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$/
    });

    /**
     * Email
     */
    $validationProvider.setDefaultMsg({
        email : {
            error : 'Invalid email address',
            success : 'Valid email address'
        }
    }).setExpression({
        email : /^([\w-]+(?:\.[\w-]+)*)@((?:[\w-]+\.)*\w[\w-]{0,66})\.([a-z]{2,6}(?:\.[a-z]{2})?)$/i
    });

    /**
     * NumbersOnly
     */
    $validationProvider.setDefaultMsg({
        numbersonly : {
            error : 'Enter numbers only',
            success : 'Valid Number'
        }
    }).setExpression({
        numbersonly : /^[0-9]*$/
    });

    /**
     * Range Validation
     */
    $validationProvider.setExpression({
        range : function(value, scope, element, attrs) {
            if (value >= parseInt(attrs.min) && value <= parseInt(attrs.max)) {
                return value;
            }
        }
    }).setDefaultMsg({
        range : {
            error : 'Number should between 5 ~ 10',
            success : 'Good'
        }
    });
} ]);

app.config([ '$httpProvider', function($httpProvider) {
    $httpProvider.interceptors.push('myInterceptor');
    $httpProvider.defaults.headers.common["X-Requested-With"] = 'XMLHttpRequest';
} ]);

app.factory('myInterceptor', function($q, $location, logger, $log) {
    return {
        'responseError' : function(rejection) {
            // do something on error
            if (rejection.status == 401) {
                window.location = "login?l=false&s=false";
            }
            if (rejection.status == 403) {
                $location.path('/home/dashboard');
                logger.logError("Access Denied");
            }
            return $q.reject(rejection);
        }
    }
});

app.config(function(cfpLoadingBarProvider) {
    cfpLoadingBarProvider.includeBar = false;
    cfpLoadingBarProvider.spinnerTemplate = '<div id="loading-bar-spinner">' + '<div class="cg-busy-default-sign">' + '<div class="cg-busy-default-spinner">' + '<div class="bar1"></div>' + '<div class="bar2"></div>' + '<div class="bar3"></div>' + '<div class="bar4"></div>' + '<div class="bar5"></div>' + '<div class="bar6"></div>' + '<div class="bar7"></div>' + '<div class="bar8"></div>' + '<div class="bar9"></div>' + '<div class="bar10"></div>' + '<div class="bar11"></div>' + '<div class="bar12"></div>' + '</div>' + '<div class="cg-busy-default-text ng-binding">Loading...</div>' + '</div>' + '</div>';
});

app.config([ 'KeepaliveProvider', 'IdleProvider', function(KeepaliveProvider, IdleProvider) {
    IdleProvider.idle(10790);
    IdleProvider.timeout(10);
    KeepaliveProvider.interval(10800);
} ]);

// assume myApp was defined according to the "Configure" example above
app.run([ 'Idle', function(Idle) {
    Idle.watch();
} ]);

app.run(function($rootScope, $state, $stateParams) {
    $rootScope.$state = $state;
    $rootScope.$stateParams = $stateParams;
    // Accepts Numbers Only
    $rootScope.numExp = '^[0-9]*$';
    // Accepts numbers and Decimal numbers only
    $rootScope.decimalExp = '^(?:[1-9]\d*|0)?(?:\.\d+)?$';
});

app.filter('propsFilter', function() {
    return function(items, props) {
      var out = [];
      if (angular.isArray(items)) {
        items.forEach(function(item) {
          var itemMatches = false;

          var keys = Object.keys(props);
          for (var i = 0; i < keys.length; i++) {
            var prop = keys[i];
            var text = props[prop].toLowerCase();
            if (item[prop].toString().toLowerCase().indexOf(text) !== -1) {
              itemMatches = true;
              break;
            }
          }

          if (itemMatches) {
            out.push(item);
          }
        });
      } else {
        // Let the output be the input untouched
        out = items;
      }
      return out;
    }
  });
app.directive('bindHtmlUnsafe', function( $compile ) {
    return function( $scope, $element, $attrs ) {

        var compile = function( newHTML ) { // Create re-useable compile function
            newHTML = $compile(newHTML)($scope); // Compile html
            $element.html('').append(newHTML); // Clear and append it
        };

        var htmlName = $attrs.bindHtmlUnsafe; // Get the name of the variable 
                                              // Where the HTML is stored

        $scope.$watch(htmlName, function( newHTML ) { // Watch for changes to 
                                                      // the HTML
            if(!newHTML) return;
            compile(newHTML);   // Compile it
        });

    };
});

app.directive('scrollPosition', function ($window) {
    return function (scope, element, attrs) {
      var w = element[0];
      //var w = $window;
      angular.element(w).bind('scroll', function () {
        scope.$apply(function () {
          if (w.scrollTop + w.offsetHeight >= w.scrollHeight) {
            scope.display_limit = scope.display_limit + 50;
          }
        });
      });
    }
  });

app.directive('bufferedScroll', function ($parse) {
    return function ($scope, element, attrs) {
      var handler = $parse(attrs.bufferedScroll);
      element.scroll(function (evt) {
        var scrollTop    = element[0].scrollTop,
            scrollHeight = element[0].scrollHeight,
            offsetHeight = element[0].offsetHeight;
        var lowHeight = scrollHeight -50;
        var highHeight = scrollHeight;
        if ( (scrollTop + offsetHeight) >= lowHeight  || (scrollTop + offsetHeight) === highHeight ) {
          $scope.$apply(function () {
            handler($scope);
          });
        }
      });
    };
  });

app.run(function($rootScope, $location, $window) {
	
	$rootScope.$on('$locationChangeStart', function() {
	        // Clear or hide all error newtoastr notifications on location change
	        if (typeof newtoastr !== 'undefined') {
	            newtoastr.clear(); // Hides all visible error toasts
	        }
	});
	
    /*$rootScope.$on('$locationChangeStart', function(event, newUrl, oldUrl) {
        $rootScope.oldLoc = oldUrl;
    });

    $rootScope.$on('$locationChangeSuccess', function() {
        $rootScope.actualLocation = $location.path();
    });
    $rootScope.$watch(function() {
        return $location.path()
    }, function(newLocation, oldLocation) {
        if ($rootScope.actualLocation === newLocation) {
            if ($rootScope.oldLoc != undefined) {
                var splitLocation = $rootScope.oldLoc.split("#");
                if (splitLocation[1] != undefined) {
                    history.replaceState(null, null, $rootScope.oldLoc);
                    $window.location.reload();
                }
            }
        }
    });*/
    app.directive('convertToNumber', function() {
        return {
          require: 'ngModel',
          link: function(scope, element, attrs, ngModel) {
            ngModel.$parsers.push(function(val) {
              return parseInt(val, 10);
            });
            ngModel.$formatters.push(function(val) {
              return '' + val;
            });
          }
        };
      });

    app.directive('allowOnlyNumbers', function () {
        return {
            restrict: 'A',
            link: function (scope, elm, attrs, ctrl) {
                elm.on('keydown', function (event) {
                    if (event.which == 64 || event.which == 16) {
                        // to allow numbers
                        return false;
                    } else if (event.which >= 48 && event.which <= 57) {
                        // to allow numbers
                        return true;
                    } else if (event.which >= 96 && event.which <= 105) {
                        // to allow numpad number
                        return true;
                    } else if ([9,8, 13, 27, 37, 38, 39, 40].indexOf(event.which) > -1) {
                        // to allow backspace, enter, escape, arrows
                        return true;
                    } else {
                        event.preventDefault();
                        // to stop others
                        return false;
                    }
                });
            }
        }
    });
    app.directive('allowNumberswithDecimal', function () {
        return {
            restrict: 'A',
            link: function (scope, elm, attrs, ctrl) {
                elm.on('keydown', function (event) {
                    if (event.which == 64 || event.which == 16) {
                        // to allow numbers
                        return false;
                    } else if (event.which >= 48 && event.which <= 57 || event.keyCode == 46) {
                        // to allow numbers
                        return true;
                    } else if (event.which >= 96 && event.which <= 105) {
                        // to allow numpad number
                        return true;
                    } else if ([9,8, 13, 27, 37, 38, 39, 40].indexOf(event.which) > -1) {
                        // to allow backspace, enter, escape, arrows
                        return true;
                    } else {
                        event.preventDefault();
                        // to stop others
                        return false;
                    }
                });
            }
        }
    });


    app.directive('capitalize', function() {
        return {
          require: 'ngModel',
          link: function(scope, element, attrs, modelCtrl) {
             var capitalize = function(inputValue) {
                if(inputValue == undefined) inputValue = '';
                var capitalized = inputValue.toUpperCase();
                if(capitalized !== inputValue) {
                   modelCtrl.$setViewValue(capitalized);
                   modelCtrl.$render();
                 }
                 return capitalized;
              }
              modelCtrl.$parsers.push(capitalize);
              capitalize(scope[attrs.ngModel]);  // capitalize initial value
          }
        };
     });

    var url = window.location.href.split("#");
});