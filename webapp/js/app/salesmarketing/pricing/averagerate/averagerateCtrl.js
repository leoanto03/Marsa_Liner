'use strict';
app.controller('averagerateCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {

    $scope.itemsByPage = 150;
    
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    })
    
       $scope.avgrate = {
        validFrom : '',
        validTo : '',
        pod : '',
        pol : '',
        polisocode : '',
        podisocode : '',
        sector:'',
        filename:''
    };
     
 
    
    $scope.search = function(avgrate) {
        console.log(avgrate);
        
        if(($scope.avgrate.validFrom != "" && $scope.avgrate.validFrom != undefined) || ($scope.avgrate.validTo != "" && $scope.avgrate.validTo != undefined) || ($scope.avgrate.pod != "" && $scope.avgrate.pod != undefined) ||
        ($scope.avgrate.pol != "" && $scope.avgrate.pol != undefined) || ($scope.avgrate.polisocode != "" && $scope.avgrate.polisocode != undefined) || ($scope.avgrate.podisocode != "" && $scope.avgrate.podisocode != undefined) ||
        ($scope.avgrate.sector != "" && $scope.avgrate.sector != undefined)){
        
        $scope.rowCollection = [];
        $scope.avgrate.validFrom = $('#validFrom').val();
        $scope.avgrate.validTo = $('#validTo').val();

        $http.post('app/averagerate/getlist', $scope.avgrate).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection=data.lAverageRateBean;
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
		} else {
			logger.logError("Please select at least one field for search!..");
		}
	}
    
    $scope.exportData = function(avgrate) {
	
	if(($scope.avgrate.validFrom != "" && $scope.avgrate.validFrom != undefined) || ($scope.avgrate.validTo != "" && $scope.avgrate.validTo != undefined) || ($scope.avgrate.pod != "" && $scope.avgrate.pod != undefined) ||
        ($scope.avgrate.pol != "" && $scope.avgrate.pol != undefined) || ($scope.avgrate.polisocode != "" && $scope.avgrate.polisocode != undefined) || ($scope.avgrate.podisocode != "" && $scope.avgrate.podisocode != undefined) ||
        ($scope.avgrate.sector != "" && $scope.avgrate.sector != undefined)){

        $scope.avgrate.validFrom = $('#validFrom').val();
        $scope.avgrate.validTo = $('#validTo').val();
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="AvgrateReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.avgrate.filename="AvgrateReport"+day+""+mon+""+yr+""+n+""+s+""+ms;

        console.log($scope.avgrate);
        $http.post('app/averagerate/excelExport', $scope.avgrate).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
	} else {
		logger.logError("Please select at least one field for Export!..");
	}
    };
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
 
    $scope.resetData=function(){
        $scope.avgrate = {
                validFrom : '',
                validTo : '',
                pod : '',
                pol : '',
                polisocode : '',
                podisocode : '',
                sector:''
            };
        
        $scope.rowCollection = [];
    }
    
    /* Fetching Drop Down */
    $scope.getDropdownvalue = function() {
 
     $http.get('app/commonUtility/getSector').success(function(datas) {
         $scope.sectorList = datas.commonUtilityBean;
     }).error(function(data) {

     });

     $http.get('app/TransQuot/getPort').success(function(datas) {
         $scope.port = datas;
     }).error(function(data) {

     });
     
     $http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
         $scope.portisocodelist = datas;
     }).error(function(data) {

     });
     
    }
    $scope.getDropdownvalue();
   
 
    
});

/*app.controller('averagerateCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {

    $scope.itemsByPage = 150;
    
    //Populate Grid
    $scope.getAverageRateList = function() {      
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/averagerate/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lAverageRateBean);
            }
        });
    };
    $scope.getAverageRateList();
 
  //Add
    $scope.add = function(){
        $state.go('app.salesmarketing.pricing.averagerate-add');
    };
       
     Fetching Drop Down 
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
        
    $scope.addData = function() {
        $location.path("/pricing/averagerate/add");
    };
        
 // Delete
    $scope.deleteRow = function(avgratecode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/averagerate/delete';
            $http({
                url : myURL,
                data : avgratecode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Average Rate Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Vessel Master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Vessel Master!");
            });
        });
    }; 
        
    //Edit
    $scope.editedRow = function(avgratecode) {  
         $location.url('/pricing/averagerate/edit?avgratecode='+avgratecode);  
         $scope.getDropdownvalue();
   }
    
});*/
