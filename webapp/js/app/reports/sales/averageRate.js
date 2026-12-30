'use strict';
app.controller('averageRateCtrl', function($scope, $rootScope, $http, $location, $timeout,logger, ngDialog, utilsService,$state,sharedProperties,$window,$stateParams) {
     
    $scope.rowCollection = [];
    $scope.displayedCollection = []; 
    
    $scope.loadingAvgReport={         
     pol:'',
     pod:'',
     validFrom:'',
     validTo:'',
     method: 'N'
    }   
    
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.generateSel('pod_id');
    $scope.generateSel('pol_id');
 
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
        $scope.podList = datas;
        $scope.potList =datas;
        $scope.cleardata('pod_id');
        $scope.cleardata('pol_id');
    });
    
    $http.get('app/freightmanifest/slot').success(function(datas) {
        $scope.slotList = datas;
        $scope.loadingAvgReport.slot='BA1000';
    }).error(function(data) {
    });
    
   
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    
    $scope.viewMonthReport = function(){ 
	
       $scope.loadingAvgReport.pol=$scope.checkundefined($scope.pol)?'':$scope.pol.join(",");
        $scope.loadingAvgReport.pod=$scope.checkundefined($scope.pod)?'':$scope.pod.join(","); 
        
      if(($scope.loadingAvgReport.pod != "" && $scope.loadingAvgReport.pod != undefined) || ($scope.loadingAvgReport.pol != "" && $scope.loadingAvgReport.pol != undefined) || 
        ($scope.loadingAvgReport.validTo != "" && $scope.loadingAvgReport.validTo != undefined) || ($scope.loadingAvgReport.validFrom != "" && $scope.loadingAvgReport.validFrom != undefined)){
	
        $http.post('app/loadingAvg/averageRate',$scope.loadingAvgReport).success(function(datas) {  
            $scope.rowCollection=   datas.lAverageRevBean; 
        }).error(function(datas) {
        });
        
        }else{
			logger.logError("Please select at least one field for Search!..");
		}
        
    }
    
 
   
    
$scope.reportexcelexport=function(){
    
    var d = new Date();
    var n = d.getMinutes();
    var s = d.getSeconds();
    var mon=Number(d.getMonth())+1;
    var day=d.getDate();
    var yr=d.getFullYear();
    var ms=d.getMilliseconds();
    
   $scope.filename="AverageRate"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
    
    $scope.loadingAvgReport.filename="AverageRate"+day+""+mon+""+yr+""+n+""+s+""+ms;
    
    $scope.loadingAvgReport.pol=$scope.checkundefined($scope.pol)?'':$scope.pol.join(",");
    $scope.loadingAvgReport.pod=$scope.checkundefined($scope.pod)?'':$scope.pod.join(","); 
    
     if(($scope.loadingAvgReport.pod != "" && $scope.loadingAvgReport.pod != undefined) || ($scope.loadingAvgReport.pol != "" && $scope.loadingAvgReport.pol != undefined) || 
        ($scope.loadingAvgReport.validTo != "" && $scope.loadingAvgReport.validTo != undefined) || ($scope.loadingAvgReport.validFrom != "" && $scope.loadingAvgReport.validFrom != undefined)){
    
        
        $http.post('app/loadingAvg/averageRateexcel', $scope.loadingAvgReport).success(function(data) {
          $('#excelexportdataXl').remove();
            $('.excelexportdata').append('<div id="excelexportdataXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                       $('#excelexportdataXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                       $('#tbExcelExport').simulateClick('click');
             
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        }else{
			logger.logError("Please select at least one field for Export!..");
		}
        
    }

    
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
    
    
    
    
});


app.controller('averageRevenueCtrl', function($scope, $rootScope, $http, $location, $timeout,logger, ngDialog, utilsService,$state,sharedProperties,$window,$stateParams) {
     
    $scope.rowCollection = [];
    $scope.displayedCollection = []; 
    
    $scope.loadingAvgReport={      
     voyage:'',
     pol:'',
     pod:'',
     fpod:'',
     validFrom:'',
     validTo:'',
     bound:'',
     sector:'',
     method: 'N'
    }   
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.generateSel('pod_id');
    $scope.generateSel('fpod_id');
    $scope.generateSel('pol_id');
    $scope.generateSel('sectorList_id');
    
    
     $scope.legList = [ {
        id : '0',
        text : 'All'
    }, {
        id : 'WB',
        text : 'West Bound (WB)'
    }, {
        id : 'EB',
        text : 'East Bound (EB)'
    }, {
        id : 'NB',
        text : 'North Bound (NB)'
    }, {
        id : 'SB',
        text : 'South Bound(SB)'
    }, ];

    $scope.MserviceList = [ {
        id : 'Y',
        text : 'Yes'
    }, {
        id : 'N',
        text : 'No'
    }  ];
    
    $http.get('app/jvreport/voyage').success(function(datas) {
        $scope.voyageList = datas.lJvTariffBean;
    });
    
    $scope.$watch('sector', function (newValue, oldValue) {
        if (newValue && newValue !== '') {
            var url = 'app/loadingAvg/getVoyageService?service=' + newValue;
            $http.post(url).success(function (data) {
                $scope.voyageList = data;
            }).error(function () {
                logger.logError("Error loading vessels. Please try again.");
            });
        } 
    });
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
        $scope.podList = datas;
        $scope.potList =datas;
        $scope.cleardata('fpod_id');
        $scope.cleardata('pod_id');
        $scope.cleardata('pol_id');
    });
    $scope.$watch('loadingAvgReport.voyage', function (newValue, oldValue) {
        if (newValue && newValue !== '') {
            var url = 'app/commonUtility//getPortByVoyage?voyageId=' + newValue;
            $http.post(url).success(function (data) {
                $scope.polList = data.portList;
        		$scope.podList = data.portList;
        		$scope.cleardata('fpod_id');
		        $scope.cleardata('pod_id');
		        $scope.cleardata('pol_id');
            }).error(function () {
                logger.logError("Error loading vessels. Please try again.");
            });
        } 
    });
    
    $http.get('app/freightmanifest/slot').success(function(datas) {
        $scope.slotList = datas;
        $scope.loadingAvgReport.slot='BA1000';
    }).error(function(data) {
    });
    $http.get('app/reportBuilder/getServiceData').success(function(datas) {
            $scope.sectorList = datas.lReportBuilderBean;           
         $scope.cleardata('sectorList_id');
       
    }).error(function(data) {
    });
   
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    
    $scope.viewMonthReport = function(){
	
       $scope.loadingAvgReport.pol=$scope.checkundefined($scope.pol)?'':$scope.pol.join(",");
        $scope.loadingAvgReport.pod=$scope.checkundefined($scope.pod)?'':$scope.pod.join(","); 
        $scope.loadingAvgReport.fpod=$scope.checkundefined($scope.fpod)?'':$scope.fpod.join(","); 
        $scope.loadingAvgReport.sector=$scope.checkundefined($scope.sector)?'':$scope.sector.join(","); 
        
        if(($scope.loadingAvgReport.fpod != "" && $scope.loadingAvgReport.fpod != undefined) || ($scope.loadingAvgReport.pod != "" && $scope.loadingAvgReport.pod != undefined) || ($scope.loadingAvgReport.pol != "" && $scope.loadingAvgReport.pol != undefined) || ($scope.loadingAvgReport.voyage != "" && $scope.loadingAvgReport.voyage != undefined) ||
        ($scope.loadingAvgReport.validTo != "" && $scope.loadingAvgReport.validTo != undefined) || ($scope.loadingAvgReport.validFrom != "" && $scope.loadingAvgReport.validFrom != undefined)){
     
        $http.post('app/loadingAvg/averageRevenue',$scope.loadingAvgReport).success(function(datas) {  
            $scope.rowCollection=   datas.lAverageRevBean; 
        }).error(function(datas) {
        });
        
         }else{
			logger.logError("Please select at least one field for Search Other than Slot!..");
		}
    }
    
 
   
    
$scope.reportexcelexport=function(){
    
    var d = new Date();
    var n = d.getMinutes();
    var s = d.getSeconds();
    var mon=Number(d.getMonth())+1;
    var day=d.getDate();
    var yr=d.getFullYear();
    var ms=d.getMilliseconds();
    
   $scope.filename="AverageRevenue"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
    
    $scope.loadingAvgReport.filename="AverageRevenue"+day+""+mon+""+yr+""+n+""+s+""+ms;
    
    $scope.loadingAvgReport.pol=$scope.checkundefined($scope.pol)?'':$scope.pol.join(",");
    $scope.loadingAvgReport.pod=$scope.checkundefined($scope.pod)?'':$scope.pod.join(","); 
    $scope.loadingAvgReport.fpod=$scope.checkundefined($scope.fpod)?'':$scope.fpod.join(","); 
    $scope.loadingAvgReport.sector=$scope.checkundefined($scope.sector)?'':$scope.sector.join(","); 
    
     if(($scope.loadingAvgReport.fpod != "" && $scope.loadingAvgReport.fpod != undefined) || ($scope.loadingAvgReport.pod != "" && $scope.loadingAvgReport.pod != undefined) || ($scope.loadingAvgReport.pol != "" && $scope.loadingAvgReport.pol != undefined) || ($scope.loadingAvgReport.voyage != "" && $scope.loadingAvgReport.voyage != undefined) ||
        ($scope.loadingAvgReport.validTo != "" && $scope.loadingAvgReport.validTo != undefined) || ($scope.loadingAvgReport.validFrom != "" && $scope.loadingAvgReport.validFrom != undefined) || ($scope.loadingAvgReport.sectorList != "" && $scope.loadingAvgReport.sectorList != undefined)){
        
        $http.post('app/loadingAvg/averageRevenueexcel', $scope.loadingAvgReport).success(function(data) {
          $('#excelexportdataXl').remove();
            $('.excelexportdata').append('<div id="excelexportdataXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                       $('#excelexportdataXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                       $('#tbExcelExport').simulateClick('click');
             
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
         }else{
			logger.logError("Please select at least one field for Export Other than Slot!..");
		}
        
    }

    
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
    
    
    
    
});

