'use strict';
app.controller('averagerateAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties) {
    
    $scope.podListhands = [];
    $scope.polListhands = [];
    $scope.AverageRateMasterData=sharedProperties.getObject();
    $scope.AverageRateMasterData.edit=false;
         
    $scope.FetchPort = function()
    {
   $http.post('app/averagerate/getpol').success(function(datas) {
            $scope.polList = datas;
            $scope.podList = datas;
            $scope.hansonpol = [];
            $scope.hansonpod = [];  
            angular.forEach(datas, function(value, key) {
            $scope.hansonpol.push(value.pol);
            $scope.hansonpod.push(value.pol);        
        });  
            $scope.polListhands = $scope.hansonpol;
            $scope.podListhands = $scope.hansonpod;            
            var  columnsval = [
              {
                  data : 'pol',
                  type : 'autocomplete',
                  source :$scope.polListhands
              }, {
                  data : 'pod',
                  type : 'autocomplete',
                  source :$scope.podListhands
              }, {
                  data : 'validfromDate',
                  type : 'date',
                  dateFormat: 'DD/MM/YYYY'
              }, {
                  data : 'validtillDate',
                  type : 'date', 
                  dateFormat: 'DD/MM/YYYY'                
              }, {
                  data : 'm20',
                  type : 'numeric'
              }, {
                  data : 'm40',
                  type : 'numeric'
              },  {
                  data : 'd20',
                  type : 'numeric'
              }, {
                  data : 'd40',
                  type : 'numeric'
              },  {
                  data : 'r20',
                  type : 'numeric'
              }, {
                  data : 'r40',
                  type : 'numeric'
              }            
              ]
            bookingHandson.updateSettings({columns:columnsval});     
    }).error(function(data) {        
    });
    };
       
    var myData = [];
    for ( var i = 0; i < 1; i++) {
        var json = {
            pol: '',
            pod : '',
            validfromDate:'',
            validtillDate:'',
            m20 :'' ,
            m40 :'' ,
            d20 :'' ,
            d40 :'' ,
            r20 : '',
            r40 :''
        };
        myData.push(json);
       }
            
    var container = document.getElementById('exampleGrid'), save = $('save'), bookingHandson;
    bookingHandson = new Handsontable(container, {       
        data : myData,
        manualColumnFreeze : true,
        stretchH : 'all',
        contextMenu : true,
        nativeScrollbars : true,           
        formulas : true,
        autoWrapRow:true,
        colWidths : [  60, 60, 100, 100, 40, 40, 40, 40,40,40],
        colHeaders : [  'POL', 'POD','ValidFrom','ValidTill','M20', 'M40',  'D20', 'D40','R20', 'R40'],       
        columns : [
          {
            data : 'pol',
            type : 'autocomplete',
            source :$scope.polListhands
        }, {
            data : 'pod',
            type : 'autocomplete',
            source :$scope.podListhands
        },{
            data : 'validfromDate',
            type : 'date', 
            dateFormat: 'DD/MM/YYYY'
        }, {
            data : 'validtillDate',
            type : 'date',
            dateFormat: 'DD/MM/YYYY'            
        }, {
            data : 'm20',
            type : 'numeric'
        }, {
            data : 'm40',
            type : 'numeric'
        },  {
            data : 'd20',
            type : 'numeric'
        }, {
            data : 'd40',
            type : 'numeric'
        },  {
            data : 'r20',
            type : 'numeric'
        }, {
            data : 'r40',
            type : 'numeric'
        }, 
      ]         
            });
        
    $scope.FetchPort();
       
    $("#addRow").click(function(e)
    {
        var gtdata = bookingHandson.getData();
        bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
        bookingHandson.render();
    });
    
    $("#deleteRow").click(function() {
        var $container = $("#bookingRequestHandson");
        var data = bookingHandson.getData();
        if (data.length > 1) {
            bookingHandson.alter('remove_row', parseInt(data.length - 1));
        }
    });
        
    $scope.cancel=function()
    {
        $location.path("/averagerate/list");
    }
    
    var objWholeData = {
            'averageRateBean' : bookingHandson.getData()
        };
    
    $scope.save=function()
    {  
    var myURL = 'app/averagerate/add';
    $http({
        url : myURL,
        data : objWholeData,
        method : 'post',
        dataType : 'json',
        headers : {
            'Accept' : 'application/json',
            'Content-Type' : 'application/json'
        }
    }).success(function(data) {
        if (!data) {
            logger.logError("Average Rate Not Added!");
        } else {
            $location.path('/averagerate/list');
        }
    }).error(function(data) {
    });
    }
      
});