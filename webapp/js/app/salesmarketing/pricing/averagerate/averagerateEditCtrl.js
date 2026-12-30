'use strict';
app.controller('averagerateEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties) {
    
    $scope.podListhands = [];
    $scope.polListhands = [];
    var objWholeData;
    
    $scope.AverageRateMasterData = {            
            pol : '',
            pod : '',
            m20:'',
            m40:'',
            d20:'',
            d40:'',
            r20:'',
            r40:'',
            avgratecode:'',
            edit:true          
};
       
    /* Fetching Drop Down */

    $scope.getDropdownvalue = function() {

        $http.get('app/averagerate/getpol').success(function(datas) {
           $scope.polList = datas;
       }).error(function(data) {
        });
               
     $http.get('app/averagerate/getpod').success(function(datas) {
           $scope.podList = datas;
        }).error(function(data) {
        });
     
    }
    $scope.getDropdownvalue();
       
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
    for ( var i = 0; i < 8; i++) {
        var json = {
            pol: '',
            pod : '',
            validfromDate:'',
            validtillDate:'',
            m20 : '',
            m40 : '',
            d20 : '',
            d40 : '',
            r20 : '',
            r40 : '',
            avgratecode:''           
        };
        myData.push(json);
       }
        
   var container = document.getElementById('exampleGrid');
   var  bookingHandson = new Handsontable(container, {
        data : myData,
        manualColumnFreeze : true,
        stretchH : 'all',
        contextMenu : true,
        nativeScrollbars : true,           
        formulas : true,
        autoWrapRow:true,
        colWidths : [  60, 60,100,100, 40, 40, 40, 40, 40, 40,40],
        colHeaders : [  'POL', 'POD','ValidFrom','ValidTill', 'M20', 'M40',  'D20', 'D40','R20', 'R40','AVG_Code'],
        columns : [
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
            type : 'numeric',
            source :$scope.AverageRateMasterData.m20
        }, {
            data : 'm40',
            type : 'numeric'
        },  {
            data : 'd20',
            type : 'numeric'
        },  {
            data : 'd40',
            type : 'numeric'
        },  {
            data : 'r20',
            type : 'numeric'
        },  {
            data : 'r40',
            type : 'numeric'
        }       
      ]          
       });
    
    $("#addRow").click(function(e) {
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

$scope.AverageRateMasterData=sharedProperties.getObject();
$scope.AverageRateMasterData.edit=true;

var avgratecode=$location.search().avgratecode;
    var myURL = 'app/averagerate/edit';
     $http({
        url : myURL,
         data :avgratecode,
         method : 'post',
         dataType : 'json',
         headers : {
             'Accept' : 'application/json','Content-Type' : 'application/json'
         }
    }).success(function(result) {
        var rlen = bookingHandson.countRows();
        for ( var j = 0; j < rlen; j++) {
            var rownum = j;
            bookingHandson.loadData(result);  
             objWholeData = {
                    'averageRateBean' : bookingHandson.getData()
                };
        }      
    }).error(function(data) {        
    });

  $scope.FetchPort();
            
    $scope.update=function()
    {  
    var myURL = 'app/averagerate/update';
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
            logger.logError("Booking Request Not Added!");
        } else {
            $location.path('/averagerate/list');
        }
    }).error(function(data) {
    });
    }
       
});