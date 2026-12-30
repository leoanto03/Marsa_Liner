'use strict';
app.controller('trialbalanceconsoildatedreportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout,utilsService,$compile) {

    $('#gl_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#gl_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });

    $scope.trialbalancecons = {
            subGroupCode:'',
            groupCode:'',
            companyCode:'',
            fromDate:'',
            toDate:'',
            type:'VSL',
            vesselCode:'',
            voyageCode:'',
            sectorCode:'',
            accountHeadCode:'',
            filterAccountHeadCode:'',
            mainAccountCode:'',
            subAccountCode:'',
            objCompanyCodes:[],
            objGroupCodes:[],
            applicationcompany:'',
            filePath:'',
            fileName:'',
    };

    $scope.formreset = function() {
        debugger;
        $scope.trialbalancecons = {
        		   subGroupCode:'',
                   groupCode:'',
                   companyCode:'',
                   fromDate:'',
                   toDate:'',
                   type:'VSL',
                   vesselCode:'',
                   voyageCode:'',
                   sectorCode:'',
                   accountHeadCode:'',
                   filterAccountHeadCode:'',
                   mainAccountCode:'',
                   subAccountCode:'',
                   objCompanyCodes:[],
                   objGroupCodes:[],
                   applicationcompany:'',
                   filePath:'',
                   fileName:''
        };
        $scope.cleardata('txtCompanyCode');
        $scope.cleardata('txtApplication');
     };
     
     
     $scope.cleardata=function(id){
         $timeout(function() {
             $("#"+id).multiselect('deselectAll', false);
             $("#"+id).multiselect('updateButtonText');
             $("#"+id).multiselect('rebuild');
         
         }, 2, false);
     }

    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.applicationList = [];
    $scope.vesselList = [];

    $scope.voyageList = [];
    $scope.serviceList = [];
    
    
    $("#txtCompanyCode").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    
    $("#txtApplication").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var today = dd + '-' + mm + '-' + yyyy;
  
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;
    var yyyy = today.getFullYear();
    var hh = today.getHours();
    var min = today.getMinutes();
    var ss = today.getSeconds();

    // Pad single digits with leading zeroes
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    if (hh < 10) {
        hh = '0' + hh;
    }
    if (min < 10) {
        min = '0' + min;
    }
    if (ss < 10) {
        ss = '0' + ss;
    }

    // Format as dd-mm-yyyy hh:mm:ss
    var today = dd + '-' + mm + '-' + yyyy + '-' + hh + '-' + min + '-' + ss;
   // $scope.trialbalancecons.fileName = today;
    $scope.getDropDownList = function() {
        
    	/*$http.get('app/generalLedger/getCompanyList').success(function(data) {
            console.log("data")
            console.log(data)
            $scope.companyList = data;
 
        }).error(function(data) {
        });*/
    	
    	 $http.get('app/trialBalance/getApplicationList').success(function(data) {
    		 console.log("data")
    	        console.log(data)
    	        $scope.applicationList = data;
    	 }).error(function(data) {
         });
    };
    
    $scope.getDropDownList();
    
   
    $http.get('app/trialBalance/getApplicationList').success(function(data) {
        console.log("data")
        console.log(data)
        $scope.applicationList = data;
        
        $timeout(function() {
            $('#txtApplication').multiselect('deselectAll', false);
            $('#txtApplication').multiselect('updateButtonText');
            $("#txtApplication").multiselect('rebuild');
        
        }, 2, false);
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
       

    }).error(function(data) {
    });
    
    $http.post('app/trialBalance/getApplicationCompanyListALL').success(function(data) {
		  $scope.companyList = data;
		  
		  
		  
		  $timeout(function() {
	            $('#txtCompanyCode').multiselect('deselectAll', false);
	            $('#txtCompanyCode').multiselect('updateButtonText');
	            $("#txtCompanyCode").multiselect('rebuild');
	        
	        }, 2, false);
	        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
		  
	  }).error(function(data) {
	    });
    
/*    $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
        debugger;           
        $scope.companyList = datas;    
        $timeout(function() {
            $('#txtCompanyCode').multiselect('deselectAll', false);
            $('#txtCompanyCode').multiselect('updateButtonText');
            $("#txtCompanyCode").multiselect('rebuild');
        
        }, 2, false);
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        }).error(function(datas) {
    });*/
    
    $scope.$watch('applicationCodes', function(newValue, oldValue) {
    	 if($scope.applicationCodes!=undefined){
             if($scope.applicationCodes.length>0){
                $scope.trialbalancecons.applicationcompany=$scope.applicationCodes.join(",");
             }
             }
    	if (newValue != '' && newValue != undefined) {
    	  $http.post('app/trialBalance/getApplicationCompanyList?applicationcompany='+$scope.trialbalancecons.applicationcompany).success(function(data) {
    		  $scope.companyList = data;
    		  $timeout(function() {
    	            $('#txtCompanyCode').multiselect('deselectAll', false);
    	            $('#txtCompanyCode').multiselect('updateButtonText');
    	            $("#txtCompanyCode").multiselect('rebuild');
    	        
    	        }, 2, false);
    	        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    		  
    	  }).error(function(data) {
    	    });
    	}
    });
   // }
      
    
 // Audit Report
    $scope.trialReportExcel = function(){
        debugger;
        $scope.trialbalancecons.fromDate = $('#fromDate').val();
        $scope.trialbalancecons.toDate = $('#toDate').val();
        if($scope.companyCodes!=undefined){
        if($scope.companyCodes.length>0){
            $scope.trialbalancecons.companyCode=$scope.companyCodes.join(",");
        }
    }
        if($scope.applicationCodes!=undefined){
        if($scope.applicationCodes.length>=0){
        	$scope.trialbalancecons.applicationcompany=$scope.applicationCodes.join(",");
        }
        }
       /* if($scope.companyList.id.includes('C0001')){
        	 $scope.trialbalancecons.appid=data.appid
        }*/
        
       
        if($scope.trialbalancecons.toDate !='' && $scope.trialbalancecons.fromDate != ''){
            $http.post('app/trialBalance/trialReportExcel', $scope.trialbalancecons).success(function(data) {
                if(data){
                    debugger;
                    logger.logSuccess("Exported successfully!"); today
                    $scope.trialbalancecons.filePath = "filePath/"+data.fileName;
                    $scope.trialbalancecons.fileName = data.fileName;
                    $timeout(function() {
                        $('#auditReport').simulateClick('click')
                    }, 100);
                }else{
                    logger.logError("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
      if($scope.trialbalancecons.toDate =='' && $scope.trialbalancecons.fromDate == '')
                logger.logError("Please select valid date range");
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


