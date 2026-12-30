'use strict';
app.controller('pendingWeeklyPerformanceCtrl', function($scope, $rootScope,$filter, $http,$timeout, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
   
    
    $scope.manageractualvoyage = {
            companyCode : 'C0000',
            yearName : '',
            weekName : '',
            listType:'',
            vessel:'',
            voyage:''
        }
    
    
    /// old to remove
    $scope.rowCollection = [];
    $scope.weeklyPerformanceReport = {
        companyCode : 'C0000',
        selectedDate : '',
        fromDate : '',
        toDate : '',
        year : '',
        week : ''

    }
   
    $scope.approve="";
    
    $scope.showmanageractualvoyage = function(type){
        $scope.weekvalue  = $scope.manageractualvoyage.weekName;
        $scope.yearvalue  = $scope.manageractualvoyage.yearName;
        if(( $scope.weekvalue != '' &&  $scope.weekvalue != undefined) && ($scope.yearvalue != '' && $scope.yearvalue != undefined) 
                && ($scope.manageractualvoyage.listType != '' && $scope.manageractualvoyage.listType != undefined) || ( $scope.manageractualvoyage.voyage != '' &&  $scope.manageractualvoyage.voyage != undefined)){
            
            var sharedObject = sharedProperties.getObject();
            
            
            if(( sharedObject != '' &&  sharedObject != undefined && Object.keys(sharedObject).length > 0) && type!='showList'){
                
                $scope.weekvalue=sharedObject.weekvalueConst;
                $scope.yearvalue=sharedObject.yearvalueConst;
                $scope.manageractualvoyage.listType=sharedObject.listTypeConst;
                
                $scope.manageractualvoyage.yearName=sharedObject.yearvalueConst + '';
                $scope.manageractualvoyage.weekName=sharedObject.weekvalueConst + '';
            
            
            }else{
                
                $scope.copyObject = {
                        weekvalueConst : $scope.weekvalue,
                        yearvalueConst : $scope.yearvalue,
                        listTypeConst : $scope.manageractualvoyage.listType,
                    }
              
                   sharedProperties.setObject($scope.copyObject);
               
            }
            
        var url='voyage/actualVoyage/getActualVoyageDashBoardparamWpr?year='+$scope.yearvalue+'&week='+$scope.weekvalue+'&type='+$scope.manageractualvoyage.listType+'&voyage='+$scope.manageractualvoyage.voyage;
        $http.post(url).success(function(datas){
            
            if(datas.getActualVoyagecopyList.length>0 && datas.getActualVoyagecopyList != '' &&  datas.getActualVoyagecopyList != undefined){
            $scope.rowvoyagecomDetails= datas.getActualVoyagecopyList; 
            }else{
                
                logger.logError("No Record Found!");
                $scope.rowvoyagecomDetails=[];
            }
                       
               
        }).error(function(datas){
        logger.logError("Error");
    });
    }else{
        
        logger.logError("Please select Week, Year & Type");
    }
    }

	$scope.temp = {
		voyageId: '',
		year: '',
		week: ''
	}
    
	$scope.unlockRow = function(voyageDetail) {
		
		$scope.temp.voyageId = voyageDetail.voyageId;
		$scope.temp.week = voyageDetail.weekName;
		$scope.temp.year = voyageDetail.yearName;
		
		ngDialog.close();
		ngDialog.open({
			template: 'remarks_popup',
			scope: $scope,
			controller: 'getremPopUp'
		});
	}
	
	$scope.saveRemarks = function(unlockRemarks) {
		
		ngDialog.close();

		$scope.disflag = true;
		var jsonData = {
			'voyageId': $scope.temp.voyageId,
			'year': $scope.temp.year,
			'week': $scope.temp.week,
			'remarks': unlockRemarks
		}
		

		$http.post('voyage/actualVoyage/saveUnlockRemPendingWPR', jsonData).success(function(data) {
			if (data.success) {
				logger.logSuccess("Unlocked Successfully!");
				$state.reload();
			} else {
				if(data.message){
				logger.logError(data.message);
				}else{
					logger.logError("Voyage is not Unlocked, Please check with Support..!");
				}
			}
		}).error(function(data) {
			console.log("data" + data);
		});
		
	}
    
    
    
 
    
    var formCode='F0079';

    $scope.voyagesFlag = 'A';
    $scope.tpFlag = 'V';
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselist = data.vesselList;
    });
    
    $scope.$watch('weeklyPerformanceReport.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
    $http.get('app/commonUtility/voyageList?vesselCode=' + $scope.weeklyPerformanceReport.vessel.id).success(function(data) {
        $scope.voyagelist = data;  
    });
        }
    });
    
    
    $http.get('app/agencyTariffDetails/vessel').success(function(datas) {
        $scope.vesselList = datas.lAgencyTariffDetailBean;
      //  $scope.defaultvesselList = datas.lPortTariffBean;
        $scope.tab = 0;
    }).error(function(data) {

    });
    $scope.$watch('manageractualvoyage.vessel', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                console.log(datas);
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        }

    });
    
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });

    $scope.excelReport = function() {
           $scope.weeklyPerformanceReport1 = {};
           
           $scope.weeklyPerformanceReport1.companyCode = '';
           $scope.weeklyPerformanceReport1.fromDate = '';
           $scope.weeklyPerformanceReport1.toDate = '';
           $scope.weeklyPerformanceReport1.week = $scope.manageractualvoyage.weekName;
           $scope.weeklyPerformanceReport1.year = $scope.manageractualvoyage.yearName;
           $scope.weeklyPerformanceReport1.type = $scope.manageractualvoyage.listType;
           $scope.weeklyPerformanceReport1.tpFlag = '';
           $scope.wprFilePath = "filePath/WeeklyPerformance-" + $scope.weeklyPerformanceReport1.week + ".xls";
           $scope.wprFileName = "WeeklyPerformance-" + $scope.weeklyPerformanceReport1.week + ".xls";

           var url = 'app/weekReport/viewExcelPendingWPR';
           $http.post('app/weekReport/viewExcelPendingWPR', $scope.weeklyPerformanceReport1).success(function(data) {
               if (data.success == true) {
                   logger.logSuccess("Report Exported successfully!");
                   $('#divLikId').append('<a id="wprExcelExport" stype="display:none" href="filePath/'+$scope.wprFileName+'" download="'+$scope.wprFileName+'"></a>');
                   $("#wprExcelExport").bind('click', function() {
                   });
                   $('#wprExcelExport').simulateClick('click');
               }
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
       }
    
    $scope.excelReportOpr = function() {
        $scope.weeklyPerformanceReport1 = {};
        
        $scope.weeklyPerformanceReport1.companyCode = '';
        $scope.weeklyPerformanceReport1.fromDate = '';
        $scope.weeklyPerformanceReport1.toDate = '';
        $scope.weeklyPerformanceReport1.week = $scope.manageractualvoyage.weekName;
        $scope.weeklyPerformanceReport1.year = $scope.manageractualvoyage.yearName;
        $scope.weeklyPerformanceReport1.type = $scope.manageractualvoyage.listType;
        $scope.weeklyPerformanceReport1.tpFlag = '';
        $scope.wprFilePath = "filePath/WeeklyPerformance-" + $scope.weeklyPerformanceReport1.week + ".xls";
        $scope.wprFileName = "WeeklyPerformance-" + $scope.weeklyPerformanceReport1.week + ".xls";

        var url = 'app/weekReport/viewExcelPendingWPROpr';
        $http.post('app/weekReport/viewExcelPendingWPROpr', $scope.weeklyPerformanceReport1).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $('#divLikId').append('<a id="wprExcelExport" stype="display:none" href="filePath/'+$scope.wprFileName+'" download="'+$scope.wprFileName+'"></a>');
                $("#wprExcelExport").bind('click', function() {
                });
                $('#wprExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
     
    $scope.reset = function() {
        $scope.weeklyPerformanceReport = {
            companyCode : 'C0000',
            selectedDate : '',
            fromDate : '',
            toDate : '',
            year : '',
            week : ''

        }
        $('#fromDate').val('');
        $('#toDate').val('');
        $scope.manageractualvoyage.yearName = currentYear;
    }
    
    $scope.viewPendingWeekReport = function(voyageDetail) {
        
        $state.go('app.operations.vesselreport.pendingWeeklyperformaceView', {
            voyageCode : voyageDetail.voyageId,
            week : voyageDetail.weekName,
            pendingWprStatus : voyageDetail.pendingWprStatus,
            pendingId : voyageDetail.pendingId,
            year : voyageDetail.yearName,
            approve : $scope.approve
    
        });
    }

    $scope.viewWeekReportConsolidated = function() {
        if ($('#fromDate').val() != '') {
            var fromDate = $('#fromDate').val().replace(/\//g, "-");
            $scope.weeklyPerformanceReport.fromDate = fromDate;
        }
        if ($('#toDate').val() != '') {
            var toDate = $('#toDate').val().replace(/\//g, "-");
            $scope.weeklyPerformanceReport.toDate = toDate;
        }

        $state.go('app.operations.vesselreport.weeklyperformaceView', {
            companyCode : $scope.weeklyPerformanceReport.companyCode,
            fromDate : $scope.weeklyPerformanceReport.fromDate,
            toDate : $scope.weeklyPerformanceReport.toDate,
            week : $scope.weeklyPerformanceReport.week,
            year : $scope.weeklyPerformanceReport.year,
            type : $scope.voyagesFlag,
            tpFlag : 'N'
        });
    }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks : true
    });

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    
    // get current week
    Date.prototype.getWeek = function() {
        var date = new Date(this.getTime());
        date.setHours(0, 0, 0, 0);
        // Thursday in current week decides the year.
        date.setDate(date.getDate() + 3 - (date.getDay() + 6) % 7);
        // January 4 is always in week 1.
        var week1 = new Date(date.getFullYear(), 0, 4);
        // Adjust to Thursday in week 1 and count number of weeks from date to week1.
        return 1 + Math.round(((date.getTime() - week1.getTime()) / 86400000
                              - 3 + (week1.getDay() + 6) % 7) / 7);
      }

    var d = new Date();
    var currentYear = d.getFullYear();
    var currentWeek = d.getWeek();
    
     

    $scope.getDropdownvalue = function() {
        console.log("company");
        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.companyCode =datas.companyCode ;
            $scope.companyCountry=datas.companyCountry;
            if($scope.companyCode =='C0001'){
                $http.get('app/weekReport/getCompany').success(function(datas) {
                    console.log("company list");
                    console.log(datas);
                    $scope.companyList = datas.lWeeklyPerformanceBean;
                }).error(function(data) {
                });
            }else{
                var data={id:$scope.companyCode, text:$scope.companyCountry};
                $scope.companyList=[];
                $scope.companyList.push(data);
                $scope.weeklyPerformanceReport.companyCode =datas.companyCode;
            }
        }).error(function(data) {
        });
      

        $http.get('app/weekReport/getYear').success(function(datas) {
            
            if(datas.yearList != '' && datas.yearList != undefined){
            console.log("year list");
            console.log(datas);
            $scope.yearList = datas.yearList;
            $scope.manageractualvoyage.yearName = currentYear + '';
      
            }
        }).error(function(data) {
        });

        $scope.weekList = [];
        for (var i = 1; i <= 53; i++) {
            var week = {};
            if (i < 10) {
                week.id = '0' + i;
            } else {
                week.id = '' + i;
            }
            week.text = '' + i;
            $scope.weekList.push(week);
        }
        if(currentWeek<10){
        $scope.manageractualvoyage.weekName='0'+currentWeek+'';
        }else{
        $scope.manageractualvoyage.weekName=currentWeek+'';   
        }
        console.log($scope.weekList);
        
        $http.get('app/weekReport/getStatus').success(function(datas) {
            
            $scope.typeList = datas.statusList;
            if(datas.approve){
            $scope.manageractualvoyage.listType = 'P';
            $scope.approve='A';
            }else{
            $scope.manageractualvoyage.listType = 'D';
            $scope.approve='P';
            }
            
            $scope.showmanageractualvoyage('auto');
            
        }).error(function(data) {
        });
    }
    $scope.getDropdownvalue();
    

});
app.controller('getremPopUp', function($timeout,$scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
	
	$scope.popupReason = "";
	
	$scope.popupConfirm = function() {
		ngDialog.close();
		$scope.saveRemarks($scope.popupReason);
	}

	$scope.popupCancel = function() {
        ngDialog.close();    
    }
	
});
app.controller('pendingWeeklyPerformanceCtrlView', function($timeout,$scope, $sce, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
   
   // alert('inside pendingWeeklyPerformanceCtrlView');
 
    $scope.rowCollection = [];
    var sharedObject = sharedProperties.getObject();
    $scope.rowCollection = sharedObject;
    var department = $("#department").val();
    var userId = $("#userId").val();
    $scope.wpUserId=$("#userId").val();
    $scope.isReview = false;
    $scope.enableReview = false;
    $scope.FinanceSaveButton = false;
    $scope.OpsSaveButton = false;
    $scope.FinalSaveButton = false;
    $scope.approve = $stateParams.approve;
    
    
    
    $scope.pendingwpr = {
            vesselOperator : '',
            activity : '',
            sectorName : '',
            portRotation : '',
            voyageId : '',
            week : '',
            year : '',
            status : '',
            pendingWprStatus:'',
            mainaccountCost:[],
            mainaccountRev:[],
            mainaccountCostJv:[],
            mainaccountRevJv:[]
        }
    
    
    
    $scope.yearList = [];
    $http.get('app/weekReport/getYear').success(function(datas) {
               
               if(datas.yearList != '' && datas.yearList != undefined){
               console.log("year list");
               console.log(datas);
               $scope.yearList = datas.yearList;
              
               }
           }).error(function(data) {
           });
           
           
           $scope.weekList = [];
           for (var i = 1; i <= 53; i++) {
               var week = {};
               if (i < 10) {
                   week.id = '0' + i;
               } else {
                   week.id = '' + i;
               }
               week.text = '' + i;
               $scope.weekList.push(week);
           }
           

    
    $scope.weeklyPerformanceReport = {
        companyCode : '',
        selectedDate : '',
        vesselCode : '',
        vesselName : '',
        week : '',
        fromDate : '',
        toDate : '',
        COMPLETION_DATE : '',
        SECTOR_ID : '',
        VOYAGE_ID : '',
        THIRD_PARTY : '',
        PERFORMED : '',
        PROFORMA : '',
        PORT_ROTATION : '',
        TEUS : '',
        Revenue : '',
        cost : '',
        profitLoss : '',
        companyName : '',
        id : '',
        text : '',
        year : '',
        vesselOptr : '',
        operType:'',
        voyage:''
    }
    


    
 
    
    
    $scope.freightManifest1 = {
            voyageNo : '',
            fileName : ''
        }
    
    $scope.voyageCosting = {
            filePath : '',
            filename:''
        }
    
    
    $scope.pendingblList = {
            filePath : '',
            filename:''
        }

    

    $scope.freightManifest1.voyageNo=$stateParams.voyageCode;
    $scope.pendingwpr.voyageId=$stateParams.voyageCode; 
    $scope.pendingwpr.pendingWprStatus=$stateParams.pendingWprStatus; 
    
    $scope.viewHdr = function(voyageNo) {
        $scope.weeklyPerformanceReport1 = {};
       
        $scope.weeklyPerformanceReport1.companyCode = '';
        $scope.weeklyPerformanceReport1.fromDate = '';
        $scope.weeklyPerformanceReport1.toDate = '';
        $scope.weeklyPerformanceReport1.week = $stateParams.week;
        $scope.weeklyPerformanceReport1.year = $stateParams.year;
        $scope.weeklyPerformanceReport1.voyage=$stateParams.voyageCode;
       
        $('.LoadingIndicator').show();
        $http.post('app/weekReport/getPendingWeeklyPerformanceHdr', $scope.weeklyPerformanceReport1).success(function(data) {
            if (data.success == true) {
             console.log(data);
             $scope.pendingwpr=data;
             $scope.pendingwpr.voyageId=$stateParams.voyageCode; 
             $scope.pendingwpr.pendingWprStatus=$stateParams.pendingWprStatus; 
             $scope.pendingwpr.year= $stateParams.year;
             $scope.pendingwpr.week=$stateParams.week;
             $scope.freightManifest1.voyageNo=$stateParams.voyageCode;
             $scope.freightManifest1.vesselId=data.vessel;
             $scope.calTotal();
             $('.LoadingIndicator').hide();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
  
    
    $scope.viewRevCost = function(voyageNo) {
        $scope.weeklyPerformanceReport1 = {};
       
        $scope.weeklyPerformanceReport1.companyCode = '';
        $scope.weeklyPerformanceReport1.fromDate = '';
        $scope.weeklyPerformanceReport1.toDate = '';
        $scope.weeklyPerformanceReport1.week = $stateParams.week;
        $scope.weeklyPerformanceReport1.year = $stateParams.year;
        $scope.weeklyPerformanceReport1.operType='';
        $scope.weeklyPerformanceReport1.voyage=$stateParams.voyageCode;
       
        $('.LoadingIndicator').show();
        $http.post('app/weekReport/viewRevCostPendingWpr', $scope.weeklyPerformanceReport1).success(function(data) {
            if (data.success == true) {
             console.log(data);
             $scope.pendingwpr.mainaccountRev=data.weeklyPerformanceBean.mainaccountRev;
             $scope.pendingwpr.mainaccountCost=data.weeklyPerformanceBean.mainaccountCost;
             $scope.pendingwpr.mainaccountRevJv=data.weeklyPerformanceBean.mainaccountRevJv;
             $scope.pendingwpr.mainaccountCostJv=data.weeklyPerformanceBean.mainaccountCostJv;
             $scope.calTotal();
             $('.LoadingIndicator').hide();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    



$scope.calTotal = function(voyageNo) {
    
    $scope.revTotal=0;
    $scope.costTotal=0;
    var revTotal1=0;
    var costTotal1=0;
    
    var revTotalJv=0;
    var costTotalJV=0;
    $scope.revTotalJV1=0;
    $scope.costTotalJv1=0;
    
    $scope.finalRevTotal=0;
    $scope.finalCostTotal=0;
    
    angular.forEach( $scope.pendingwpr.mainaccountRev, function(value, key) {

        revTotal1 = parseFloat(revTotal1) + parseFloat(value.balance);
        
        revTotal1= parseFloat(revTotal1).toFixed(2)

    });
    
    angular.forEach( $scope.pendingwpr.mainaccountCost, function(value, key) {
        
        costTotal1 = parseFloat(costTotal1) + parseFloat(value.balance);
        
        costTotal1= parseFloat(costTotal1).toFixed(2)
        
    });
    
    angular.forEach( $scope.pendingwpr.mainaccountRevJv, function(value, key) {
        
        revTotalJv = parseFloat(revTotalJv) + parseFloat(value.balance);
        
        revTotalJv= parseFloat(revTotalJv).toFixed(2)
        
    });
    
    
    angular.forEach( $scope.pendingwpr.mainaccountCostJv, function(value, key) {
        
        costTotalJV = parseFloat(costTotalJV) + parseFloat(value.balance);
        
        costTotalJV= parseFloat(costTotalJV).toFixed(2)
        
    });
    
    revTotal1=parseFloat(revTotal1);
    $scope.revTotal=parseFloat(revTotal1).toFixed(2);
    $scope.costTotal=parseFloat(costTotal1).toFixed(2);
    
    
    $scope.revTotalJV1=parseFloat(revTotalJv);
    $scope.costTotalJv1=parseFloat(costTotalJV);
    
    
    
    $scope.finalRevTotal= parseFloat($scope.revTotal)+ parseFloat($scope.revTotalJV1)+parseFloat($scope.pendingwpr.provisionAmt);
    $scope.finalCostTotal=parseFloat($scope.costTotal) + parseFloat($scope.costTotalJv1);
    
}



if( $scope.pendingwpr.pendingWprStatus=='Pending'){
    
$scope.viewHdr();
$scope.viewRevCost();
$scope.calTotal();

}else{
    
    $scope.weeklyPerformanceReport1 = {};
    
    $scope.weeklyPerformanceReport1.voyage=$stateParams.voyageCode;
    $scope.weeklyPerformanceReport1.pendingId=$stateParams.pendingId;
    
    
    $http.post('app/weekReport/editPendingWeeklyPerformance', $scope.weeklyPerformanceReport1).success(function(data) {
        if (data.success == true) {
         console.log(data);
         $scope.pendingwpr=data;
         $scope.freightManifest1.voyageNo=$stateParams.voyageCode;
         $scope.freightManifest1.vesselId=data.vessel;
         $scope.calTotal();
        }else{
            
            logger.logError("Error in fetching"); 
            
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    
    
}




$scope.savePendingWpr = function(bean,status) {
    
    $scope.pendingwpr.status=status;
  
    $http.post('app/weekReport/savePendingWpr', bean).success(function(data) {
        if (data.success == true) {
            
            if(status=='approve'){
            logger.logSuccess("Approved successfully!");
            $scope.cancel();
            }else{
            logger.logSuccess("Updated successfully!");
            $scope.cancel();
            }
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
}



//Pening Bl

/*$scope.ExportPendingBl = function(voyageNo) {


        $scope.filterpendingblist = {
            vessel : '',
            voyage : voyageNo,
            pol : '',
            pod : '',
            slot : '',
            company : '',
            fromDate : '',
            toDate : ''

        }


        $http.post('app/pendingBL/generateExcelReport', $scope.filterpendingblist).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $scope.pendingblList.filePath = "filePath/" + data.fileName;
                $scope.pendingblList.fileName = data.fileName;
            
                 $timeout(function() {
                    $('#tbExcelExportPBL').simulateClick('click')
                }, 100);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    

}*/

// end Pening BL

// new pending PL


$scope.exportTobeInvoice = function(voyage) {
    
    var voyage =voyage;
    var vessel = voyage.split("-");

    $scope.filterpendingblist = {
        vessel : vessel[0],
        voyage : voyage,
        pol : '',
        pod : '',
        slot : '',
        company : '',
        fromDate : '',
        toDate : ''

    }

    //console.log($scope.pendingblList);

    $http.post('app/pendingBL/generateExcelTobeInvoice', $scope.filterpendingblist).success(function(data) {
        console.log(data);
        if (data.success == true) {
            logger.logSuccess("Report Exported successfully!");
            $scope.pendingblList.filePath = "filePath/" + data.fileName;
            $scope.pendingblList.fileName = data.fileName;

            $timeout(function() {
                $('#tbExcelPlExport').simulateClick('click')
            }, 100);

        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    

}

// end new pending BL


$scope.exportVoyageCosting = function(voyageNo) {
    
    
    $scope.voyageCosting.filePath="filePath/VoyageCosting-"+voyageNo+".xlsx";
    $scope.voyageCosting.fileName="VoyageCosting-"+voyageNo+".xlsx";
    
    if(voyageNo != 'ARNI-0080'){
        
        var url = 'voyageCosting/exportExcel?voyage=' + voyageNo +'&revenueParam=FALSE' ;
        $http.get(url).success(function(data) {
            console.log(data);
            console.log(data.fileName);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#voyCostXLExport").bind('click', function() {
                });
                $('#voyCostXLExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }  else {
        
        
         var url = 'voyageCosting/exportExcel?voyage=' + voyageNo +'&revenueParam=FALSE' ;
        $http.get(url).success(function(data) {
            console.log(data);
            console.log(data.fileName);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#voyCostXLExport").bind('click', function() {
                });
                $('#voyCostXLExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
       
}


$scope.exportExcel = function(voyageNo,type){           
    
      
    if(true){  
        
        $scope.freightManifest1 = {
                vesselId : '',
                vesselName : '',
                slotId : '',
                slotAc : '',
                subSlotCode:'',
                pol : '',
                pod : '',            
                sectorName : '',      
                mloId:'',
                sailingFromDate:'',
                sailingToDate:'',
                voucherFromDate:'',
                voucherToDate:'',
                voyageNo : voyageNo,
                sectorId : '',
                invoiceNo:'',
                quotation :'',
                polList:[],
                podList:[],
                status:type
                
            };
        
        console.log("Freight Manifest after");
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        
           if(type=='freight'){
            
            $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;
            
            }
            else{
            
            $scope.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.freightManifest1.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms;
            
            }
        
         
        $http.post('app/freightmanifest/excelexportPendingWpr',$scope.freightManifest1).success(function(data) {
            if (data.success == true) {
                if(data.dynamicConList1.length>0){
                    
                  // $('#exportXl').remove();
                    if(type=='freight'){
                        $('.excel').append('<div id="exportXl"></div>');
                                var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                            
                               $('#exportXl').append(file);
                               $("#tbExcelExport").bind('click', function() {
                               });
                               $('#tbExcelExport').simulateClick('click');
                               
                        }else{
                               
                               $('.excel').append('<div id="exportXlPBL"></div>');
                               var file='<a id="tbExcelExportbl" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                           
                              $('#exportXlPBL').append(file);
                              $("#tbExcelExportbl").bind('click', function() {
                              });
                              $('#tbExcelExportbl').simulateClick('click');
                              
                         }
                    
                    
                 /*   $("#freightManifestExcelLink").bind('click', function() {
                    });
                    $('#freightManifestExcelLink').simulateClick('click');
                 */   logger.logSuccess("Exported successfully!");
                }
                else{
                    logger.logError("Record not found!"); 
                }
            }else{
                logger.logError("Failed to Export!..");
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

};


 

    $scope.cancel = function() {
        $location.path("/operations/vesselreport/pendingWeeklyperformace");
    };
    
    
 /*   $scope.ViewPendingBl = function(voyage) {  

        
        var voyage =voyage;
        var vessel = voyage.split("-");
        
            $state.go('app.finance.transaction.pendingBLViewPendindWpr', ({
                'vessel' : vessel[0],
                'voyage' : voyage,
                'pol' : '',
                'pod' : '',
                'slot' : '',
                'company' : '',
                'fromDate' : '',
                'toDate' : ''
            }));
            
            
    $window.open('/MARSALINER/#/finance/transaction/pendingBL/ViewPending?vessel=' + vessel[0] + '&voyage=' + voyage );

    }*/
    
    
 $scope.ViewFreightDetails = function(voyage) {  
     
         debugger;
         
         var voyage = voyage;
         var vessel = voyage.split("-");
         $window.open('/MARSALINER/#/transaction/freightmanifest/pendingWprview?vessel=' + vessel[0] + '&voyage=' + voyage );
         
    }
 
 
 $scope.ViewPendingBl = function(voyage) {  
     
     debugger;
     
     var voyage = voyage;
     var vessel = voyage.split("-");
     $window.open('/MARSALINER/#/transaction/freightmanifest/pendingWprbLview?vessel=' + vessel[0] + '&voyage=' + voyage );
     
}
 
 
 $scope.viewVoyageCosting = function(voyage) {  
     
     debugger;
     
     var voyage = voyage;
     var vessel = voyage.split("-");
     $window.open('/MARSALINER/#/transaction/freightmanifest/voyageCostingpendingWprview?vessel=' + vessel[0] + '&voyage=' + voyage );
     
}
 
    
    
});


app.controller('pendingWprfreightReportCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog,$modal, utilsService,$filter,sharedProperties,$window,$controller,$state,$stateParams) {
    
    //alert('inside controller wpr freight');
    
  $scope.containerTypeList =[];
  $scope.containerQtyList =[];
  $scope.loadingList =[];
  $scope.vesselCode="";
  $scope.vesselName="";
  $scope.voyage="";
  $scope.freightManifest={};
  debugger;
  
  
  if($stateParams.voyage!=null && $stateParams.voyage!=undefined  && 
          $stateParams.vessel!=null && $stateParams.vessel!=undefined){  
      
      $scope.freightManifest1={
              
              vesselId :  $stateParams.vessel,
              voyageNo : $stateParams.voyage,
              polList : [],
              podList : [],
              pol:'',
              pod:'',
              status:'freight'
              
      }
      
      var loader = $injector.get("cfpLoadingBar"); 
      loader.start(); 

      $http.post('app/freightmanifest/viewReportPendingwpr',$scope.freightManifest1 ).success(function(data) {
          console.log("data");
          console.log(data);
          
          loader.complete();
          if (data.success == true) {
              console.log("Freight manifest data");
              console.log(data);
             
              if(data.dynamicConList.length>0){
                  
              $scope.freightManifest=data;
              $scope.totContainerHdr=["20's","40's","Total Teus"];
              $scope.containerTypeList = $scope.freightManifest.containerList;
              $scope.containerQtyList =$scope.freightManifest.dynamicConList;
              $scope.loadingList =$scope.freightManifest.loadingList;
              $scope.listSize2 =$scope.freightManifest.listSize2;
              $scope.portList =$scope.freightManifest.portList;
              $scope.vesselCode=$stateParams.vessel;
              $scope.vesselName=$stateParams.vessel;
              $scope.voyage=$stateParams.voyage;
              $scope.generalInvAmount=$scope.freightManifest.generalInvAmount;
          
              
              
              }else{
                  logger.logError("Record not found!"); 
              }
          } else {
              if ($scope.dataLoopCount == 0) {
                  $scope.showEmptyLabel = true;
              }
              logger.logError("Error Please Try Again");
          }
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
}
  
  
  
  
  $scope.totalArray=[];
  $scope.calculateGrantTot = function(slottotal){
     if($scope.totalArray.length>0){
      for(var i=0;i<$scope.totalArray.length;i++){
          
          if(!isNaN(parseInt(slottotal[i]))){
              if(isNaN(parseInt($scope.totalArray[i]))){
                  $scope.totalArray[i]=0+parseInt(slottotal[i]);
              }else{
                  $scope.totalArray[i]=parseInt($scope.totalArray[i])+parseInt(slottotal[i]);
              }
          
          }
      }
  }else{
      $scope.totalArray=angular.copy(slottotal)
  }
 console.log("totalArray");
 console.log($scope.totalArray);
  }
  
  
  $scope.exportExcel = function(voyageNo,type){           
      
      
      if(true){  
          
          $scope.freightManifest1 = {
                  vesselId : '',
                  vesselName : '',
                  slotId : '',
                  slotAc : '',
                  subSlotCode:'',
                  pol : '',
                  pod : '',            
                  sectorName : '',      
                  mloId:'',
                  sailingFromDate:'',
                  sailingToDate:'',
                  voucherFromDate:'',
                  voucherToDate:'',
                  voyageNo : $stateParams.voyage,
                  sectorId : '',
                  invoiceNo:'',
                  quotation :'',
                  polList:[],
                  podList:[],
                  status:type
                  
              };
          
          console.log("Freight Manifest after");
          
          var d = new Date();
          var n = d.getMinutes();
          var s = d.getSeconds();
          var mon=Number(d.getMonth())+1;
          var day=d.getDate();
          var yr=d.getFullYear();
          var ms=d.getMilliseconds();
          
          if(type=='freight'){
          
          $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
          
          $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;
          
          }
          else{
          
          $scope.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
          
          $scope.freightManifest1.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms;
          
          }
          
           
          $http.post('app/freightmanifest/excelexportPendingWpr',$scope.freightManifest1).success(function(data) {
              if (data.success == true) {
                  if(data.dynamicConList1.length>0){
                      
                     //  $('#exportXl').remove();
                      if(type=='freight'){
                      $('.excel').append('<div id="exportXl"></div>');
                              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                          
                             $('#exportXl').append(file);
                             $("#tbExcelExport").bind('click', function() {
                             });
                             $('#tbExcelExport').simulateClick('click');
                             
                      }else{
                             
                             $('.excel').append('<div id="exportXlPBL"></div>');
                             var file='<a id="tbExcelExportbl" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                         
                            $('#exportXlPBL').append(file);
                            $("#tbExcelExportbl").bind('click', function() {
                            });
                            $('#tbExcelExportbl').simulateClick('click');
                            
                       }
                      
                   /*   $("#freightManifestExcelLink").bind('click', function() {
                      });
                      $('#freightManifestExcelLink').simulateClick('click');
                   */   logger.logSuccess("Exported successfully!");
                  }
                  else{
                      logger.logError("Record not found!"); 
                  }
              }else{
                  logger.logError("Failed to Export!..");
              }
              
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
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
  };
  

  

});

app.controller('voyageCostingWPRCtrl', function($scope, $rootScope,$injector, $http, $location, logger, $log, ngDialog,$modal, utilsService,$filter,sharedProperties,$window,$controller,$state,$stateParams) {
    
    $scope.costing={}
    
    $scope.voyageCosting = {
            filePath : '',
            filename:''
        }
    
    
    if($stateParams.voyage!=null && $stateParams.voyage!=undefined  && 
            $stateParams.vessel!=null && $stateParams.vessel!=undefined){ 
        
        var loader = $injector.get("cfpLoadingBar"); 
        loader.start();
        
        $http.post('voyageCosting/getPendingWPRVoyageCosting?voyage=' + $stateParams.voyage ).success(function(data) {
            
            loader.complete();
      
            if (data.success == true) {
                
                $scope.costing=data.voyageCosting;
               
              
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
  }
    
    
    $scope.exportVoyageCosting = function(voyageNo) {
        
        
        $scope.voyageCosting.filePath="filePath/VoyageCosting-"+$stateParams.voyage+".xlsx";
        $scope.voyageCosting.fileName="VoyageCosting-"+$stateParams.voyage+".xlsx";
        
        if(voyageNo != 'ARNI-0080'){
            
            var url = 'voyageCosting/exportExcel?voyage=' + $stateParams.voyage +'&revenueParam=FALSE' ;
            $http.get(url).success(function(data) {
                console.log(data);
                console.log(data.fileName);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $("#voyCostXLExport").bind('click', function() {
                    });
                    $('#voyCostXLExport').simulateClick('click');
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }  else {
            
            
             var url = 'voyageCosting/exportExcel?voyage=' + $stateParams.voyage +'&revenueParam=FALSE' ;
            $http.get(url).success(function(data) {
                console.log(data);
                console.log(data.fileName);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $("#voyCostXLExport").bind('click', function() {
                    });
                    $('#voyCostXLExport').simulateClick('click');
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
        }
           
    }
    
    
    
    $scope.refreshCosting = function(voyageNo) {
           var url = 'voyageCosting/exportExcel?voyage=' + $stateParams.voyage +'&revenueParam=FALSE' ;
           $http.get(url).success(function(data) {
               console.log(data);
               console.log(data.fileName);
               if (data.success == true) {
                   logger.logSuccess("Refreshed successfully!");
               }
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
           
       }
    
});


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

app.controller('weeklyPerfTeusCtrl', function($scope, $sce, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    $scope.weeklyPerformanceReport = {
            companyCode : '',
            selectedDate : '',
            vesselCode : '',
            vesselName : '',
            week : '',
            fromDate : '',
            toDate : '',
            COMPLETION_DATE : '',
            SECTOR_ID : '',
            VOYAGE_ID : '',
            THIRD_PARTY : '',
            PERFORMED : '',
            PROFORMA : '',
            PORT_ROTATION : '',
            TEUS : '',
            Revenue : '',
            cost : '',
            profitLoss : '',
            companyName : '',
            id : '',
            text : '',
            year : '',
            vesselOptr : '',
            operType:'',
            voyage:''

        }
    $scope.viewTeus = function(weekObj) {
        $scope.freightManifestBean = {
                vesselId : '',
                vesselName : '',
                slotId : '',
                slotAc : '',
                subSlotCode:'',
                pol : '',
                pod : '',            
                sectorName : '',      
                mloId:'',
                sailingFromDate:'',
                sailingToDate:'',
                voucherFromDate:'',
                voucherToDate:'',
                voyageNo : '',
                sectorId : '',
                invoiceNo:'',
                quotation :'',
                polList:[],
                podList:[]
                
            };
        $scope.freightManifestBean.voyageNo=$stateParams.voyage;
        $scope.freightManifestBean.slotId="BA1000";
        
        if($stateParams.operType=='T' && $stateParams.vesselOptr!='YML'){
            $scope.freightManifestBean.sailingFromDate=$stateParams.fromDate;
            $scope.freightManifestBean.sailingToDate=$stateParams.toDate;
         }
    
        $http.post('app/freightmanifest/viewReportPendingwpr',$scope.freightManifestBean ).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.success == true) {
                $scope.containerTypeList = data.containerList;
                $scope.containerQtyList =data.dynamicConList;
                $scope.loadingList =data.loadingList;
                $scope.listSize2 =data.listSize2;$stateParams
                $scope.portList =data.portList;
                 
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.viewTeus()
    $scope.exportTeus = function(weekObj) {
        $scope.weeklyPerformanceReport1 = {};
        $scope.weeklyPerformanceReport1 = angular.copy($scope.weeklyPerformanceReport);
        // $scope.weeklyPerformanceReport.selectedDate=$stateParams.selectedDate.replace(/-/g,
        // "/");
        $scope.weeklyPerformanceReport1.companyCode = $stateParams.companyCode;
        $scope.weeklyPerformanceReport1.fromDate = $stateParams.fromDate;
        $scope.weeklyPerformanceReport1.toDate = $stateParams.toDate;
        $scope.weeklyPerformanceReport1.week = $stateParams.week;
        $scope.weeklyPerformanceReport1.year = $stateParams.year;
        $scope.weeklyPerformanceReport1.operType=$stateParams.operType;
        $scope.weeklyPerformanceReport1.voyage=$stateParams.voyage;
        $scope.weeklyPerformanceReport1.vesselOptr=$stateParams.vesselOptr;
      //  alert(weekObj.THIRD_PARTY+" "+weekObj.vesselOptr);
        $scope.teusFilePath = "filePath/WPR_Teus_Week-" + $scope.weeklyPerformanceReport1.week + ".xlsx";
        $scope.teusFileName = "WPR_Teus_Week-" + $scope.weeklyPerformanceReport1.week + ".xlsx";

       
        $http.post('app/weekReport/teusExcelExport', $scope.weeklyPerformanceReport1).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#teusExcelExport").bind('click', function() {
                });
                $('#teusExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.cancel = function() {
        $location.path("/operations/vesselreport/weeklyperformace");
    };
});
app.controller('weeklyPerfRevCostCtrl', function($scope, $sce, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    
    $scope.weeklyPerformanceReport = {
            companyCode : '',
            selectedDate : '',
            vesselCode : '',
            vesselName : '',
            week : '',
            fromDate : '',
            toDate : '',
            COMPLETION_DATE : '',
            SECTOR_ID : '',
            VOYAGE_ID : '',
            THIRD_PARTY : '',
            PERFORMED : '',
            PROFORMA : '',
            PORT_ROTATION : '',
            TEUS : '',
            Revenue : '',
            cost : '',
            profitLoss : '',
            companyName : '',
            id : '',
            text : '',
            year : '',
            vesselOptr : '',
            operType:'',
            voyage:''

        }
    
$scope.viewRevenueCost = function(voyageNo) {
        $scope.weeklyPerformanceReport1 = {};
       
        $scope.weeklyPerformanceReport1.companyCode = $stateParams.companyCode;
        $scope.weeklyPerformanceReport1.fromDate = $stateParams.fromDate;
        $scope.weeklyPerformanceReport1.toDate = $stateParams.toDate;
        $scope.weeklyPerformanceReport1.week = $stateParams.week;
        $scope.weeklyPerformanceReport1.year = $stateParams.year;
        $scope.weeklyPerformanceReport1.operType=$stateParams.operType;
        $scope.weeklyPerformanceReport1.voyage=$stateParams.voyage;
       
        $('.LoadingIndicator').show();
        $http.post('app/weekReport/viewRevCost', $scope.weeklyPerformanceReport1).success(function(data) {
            if (data.success == true) {
             console.log(data);
             $scope.weeklyPerformanceBean=data.weeklyPerformanceBean;
             $('.LoadingIndicator').hide();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
$scope.viewRevenueCost();
$scope.excelExport = function() {
    $scope.weeklyPerformanceReport1 = {};
    $scope.weeklyPerformanceReport1 = angular.copy($scope.weeklyPerformanceReport);
    // $scope.weeklyPerformanceReport.selectedDate=$stateParams.selectedDate.replace(/-/g,
    // "/");
    $scope.weeklyPerformanceReport1.companyCode = $stateParams.companyCode;
    $scope.weeklyPerformanceReport1.fromDate = $stateParams.fromDate;
    $scope.weeklyPerformanceReport1.toDate = $stateParams.toDate;
    $scope.weeklyPerformanceReport1.week = $stateParams.week;
    $scope.weeklyPerformanceReport1.year = $stateParams.year;
    $scope.weeklyPerformanceReport1.operType=$stateParams.operType;
    $scope.weeklyPerformanceReport1.voyage=$stateParams.voyage;
    $scope.revFilePath = "filePath/Revenue-" + $scope.weeklyPerformanceReport1.week + ".xls";
    $scope.revFileName = "Revenue-" + $scope.weeklyPerformanceReport1.week + ".xls";

    if($stateParams.operType=='cost'){
        $scope.costFilePath = "filePath/Cost-" + $scope.weeklyPerformanceReport1.week + ".xls";
        $scope.costFileName = "Cost-" + $scope.weeklyPerformanceReport1.week + ".xls";

    }
   
   
    $http.post('app/weekReport/viewRevCostExcel', $scope.weeklyPerformanceReport1).success(function(data) {
        if (data.success == true) {
            if($stateParams.operType=='cost'){
                logger.logSuccess("Report Exported successfully!");
                $("#costExcelExport").bind('click', function() {
                });
                $('#costExcelExport').simulateClick('click');
            }else{
                logger.logSuccess("Report Exported successfully!");
                $("#revExcelExport").bind('click', function() {
                });
                $('#revExcelExport').simulateClick('click');
            }
         
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
}
$scope.cancel = function() {
    $location.path("/operations/vesselreport/weeklyperformace");
};
});

app.controller('wprchangeCtrl', function($scope, $sce, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    console.log("waychctrl");
    $scope.$watch('rowCollection[$index].provisionalRevenue', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if($scope.rowCollection[$scope.$index].provisionalRevenue=='-'){
                newValue = '0';
            }
            if(oldValue=='-'){
                oldValue = '0';
            }
            $scope.rowCollection[$scope.$index].profitLoss=parseFloat($scope.rowCollection[$scope.$index].profitLoss)-oldValue+parseFloat(newValue);
            $scope.rowCollection[$scope.$index].totalRevenue=parseFloat($scope.rowCollection[$scope.$index].totalRevenue)-oldValue+parseFloat(newValue);
            if($scope.rowCollection[$scope.$index].changeRevComment==null || $scope.rowCollection[$scope.$index].changeRevComment=='' || $scope.rowCollection[$scope.$index].changeRevComment==undefined){
//                $scope.rowCollection[$scope.$index].changeRevComment = oldValue;
            }
            $scope.setTotals1();
        }
    });
    
    $scope.$watch('rowCollection[$index].provisionalCost', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(newValue=='-'){
                newValue = '0';
            }
            if(oldValue=='-'){
                oldValue = '0';
            }
            $scope.rowCollection[$scope.$index].profitLoss=parseFloat($scope.rowCollection[$scope.$index].profitLoss)-oldValue-Math.abs(parseFloat(newValue));
            $scope.rowCollection[$scope.$index].totalCost=parseFloat($scope.rowCollection[$scope.$index].totalCost)-oldValue+Math.abs(parseFloat(newValue));
            if($scope.rowCollection[$scope.$index].changeCostComment==null || $scope.rowCollection[$scope.$index].changeCostComment=='' || $scope.rowCollection[$scope.$index].changeCostComment==undefined){
//                $scope.rowCollection[$scope.$index].changeCostComment = oldValue;
            }
            $scope.setTotals1();
        }
    });
    
   
    
});

app.controller('wprchangeTPCtrl', function($scope, $sce, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    console.log("waychTPctrl");
    $scope.$watch('rowCollection1[$index].provisionalRevenue', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(newValue=='-'){
                newValue = '0';
            }
            if(oldValue=='-'){
                oldValue = '0';
            }
            $scope.rowCollection1[$scope.$index].profitLoss=parseFloat($scope.rowCollection1[$scope.$index].profitLoss)-oldValue+parseFloat(newValue);
            $scope.rowCollection1[$scope.$index].totalRevenue=parseFloat($scope.rowCollection1[$scope.$index].totalRevenue)-oldValue+parseFloat(newValue);
            if($scope.rowCollection1[$scope.$index].changeRevComment==null || $scope.rowCollection1[$scope.$index].changeRevComment=='' || $scope.rowCollection1[$scope.$index].changeRevComment==undefined){
//                $scope.rowCollection1[$scope.$index].changeRevComment = oldValue;
            }
            $scope.setTotals1();
        }
    });

    
});


app.filter('sumByKey', function () {
    //   alert("filer");
       return function (data, key) {    
           if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
               return 0;
           }
         
           var sum = 0;
           for (var i = data.length - 1; i >= 0; i--) {
               if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
               sum += parseInt(data[i][key]);
               }
           }          
           return sum;
       };
   });
   
     app.filter('sumByKeyAmount', function () {
         //   alert("filer");
            return function (data, key) {    
                if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                    return 0;
                }
              
                var sum = 0;
                for (var i = data.length - 1; i >= 0; i--) {
                    if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                    sum += parseFloat(data[i][key]);
                    }
                }   
                sum=(sum>0)?sum.toFixed(2):0;
                return sum;
            };
        });
     
     app.filter('generalInvoiceTot', function () {
         //   alert("filer");
            return function (data, key,giamt) {    
                if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                    return 0;
                }
              console.log(giamt);
                var sum = 0;
                for (var i = data.length - 1; i >= 0; i--) {
                    if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                    sum += parseFloat(data[i][key]);
                    }
                }   
                sum=(sum>0)?sum.toFixed(2):0;
                sum=parseFloat(sum)+parseFloat(giamt);
                return sum;
            };
        });
     
     app.filter('sumBySTKeyAmount', function () {
         //   alert("filer");
            return function (data, key,polId,podId) {    
                if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                    return 0;
                }
              
                var sum = 0;
                for (var i = data.length - 1; i >= 0; i--) {
                    
                    if(data[i]['polId']==polId && data[i]['podId']==podId)
                       
                        if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                            //console.log("sum==="+data[i][key]+"="+(data[i][key]).length);
                            sum += parseFloat(data[i][key]);
                        }
                }   
                sum=(sum>0)?sum.toFixed(2):0;
                return sum;
            };
        });
     
     app.filter('sumBySTKey', function () {
    //   alert("filer");
       return function (data, key,polId,podId) {    
           if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
               return 0;
           }
         
           var sum = 0;
           for (var i = data.length - 1; i >= 0; i--) {
               
               if(data[i]['polId']==polId && data[i]['podId']==podId)
                  
                   if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                       //console.log("sum==="+data[i][key]+"="+(data[i][key]).length);
                       sum += parseInt(data[i][key]);
                   }
           }          
           return sum;
       };
   });
   
     app.filter('sumByArr', function () {
     //  alert("filer");
       return function (data,indx,indx1,polId,podId) {           
           if (typeof (data) === 'undefined') {
               return 0;
           }
       
           var sum = 0;           
           for (var i = 0; i <=indx1; i++) {
               if(data[i].polId==polId && data[i].podId==podId)
               sum = sum + parseInt(data[i].quantityList[indx]);
           }
                 
           return sum;
       };
   });
     app.filter('sumByGTArr', function () {
    //   alert("filer");
       return function (data,indx) {           
           if (typeof (data) === 'undefined') {
               return 0;
           }
          var sum = 0;           
           for (var i = 0; i < data.length; i++) {
            //   console.log("grand total="+data[i].quantityList[indx]);
               sum = sum + parseInt(data[i].quantityList[indx]);
           }
                 
           return sum;
       };
       
       
   });
     app.filter('sumByGTArr1', function () {
         //   alert("filer");
          return function (data,indx) {    
              console.log(indx);
             /*   if (typeof (data) === 'undefined') {
                    return 0;
                }
               var sum = 0;       
               console.log(data);
               for (var j = 0; j < data.length; j++) {
               var slotTot=data[j].slotTotal;
            //   console.log(j+"=="+indx);
                for (var i = 0; i < slotTot.length; i++) {
               //     console.log("grand total="+slotTot[indx]);
                    sum = sum +parseInt(slotTot[indx]);
                }
               }*/
                  var sum=0;    
                return sum;
            };
 });
     
     
     app.controller('pendingWprBlfreightformatReportCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog,$modal, utilsService,$filter,sharedProperties,$window,$controller,$state,$stateParams) {
         
         //alert('inside controller wpr freight');
         
       $scope.containerTypeList =[];
       $scope.containerQtyList =[];
       $scope.loadingList =[];
       $scope.vesselCode="";
       $scope.vesselName="";
       $scope.voyage="";
       $scope.freightManifest={};
       debugger;
       
       
       if($stateParams.voyage!=null && $stateParams.voyage!=undefined  && 
               $stateParams.vessel!=null && $stateParams.vessel!=undefined){  
           
           $scope.freightManifest1={
                   
                   vesselId :  $stateParams.vessel,
                   voyageNo : $stateParams.voyage,
                   polList : [],
                   podList : [],
                   pol:'',
                   pod:'',
                   status:'blFreight'
                   
           }
           
           var loader = $injector.get("cfpLoadingBar"); 
           loader.start(); 

           $http.post('app/freightmanifest/viewReportPendingwpr',$scope.freightManifest1 ).success(function(data) {
               console.log("data");
               console.log(data);
               
               loader.complete();
               if (data.success == true) {
                   console.log("Freight manifest data");
                   console.log(data);
                  
                   if(data.dynamicConList.length>0){
                       
                   $scope.freightManifest=data;
                   $scope.totContainerHdr=["20's","40's","Total Teus"];
                   $scope.containerTypeList = $scope.freightManifest.containerList;
                   $scope.containerQtyList =$scope.freightManifest.dynamicConList;
                   $scope.loadingList =$scope.freightManifest.loadingList;
                   $scope.listSize2 =$scope.freightManifest.listSize2;
                   $scope.portList =$scope.freightManifest.portList;
                   $scope.vesselCode=$stateParams.vessel;
                   $scope.vesselName=$stateParams.vessel;
                   $scope.voyage=$stateParams.voyage;
                   $scope.generalInvAmount=$scope.freightManifest.generalInvAmount;
               
                   
                   
                   }else{
                       logger.logError("Record not found!"); 
                   }
               } else {
                   if ($scope.dataLoopCount == 0) {
                       $scope.showEmptyLabel = true;
                   }
                   logger.logError("Error Please Try Again");
               }
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
     }
       
       
       
       
       $scope.totalArray=[];
       $scope.calculateGrantTot = function(slottotal){
          if($scope.totalArray.length>0){
           for(var i=0;i<$scope.totalArray.length;i++){
               
               if(!isNaN(parseInt(slottotal[i]))){
                   if(isNaN(parseInt($scope.totalArray[i]))){
                       $scope.totalArray[i]=0+parseInt(slottotal[i]);
                   }else{
                       $scope.totalArray[i]=parseInt($scope.totalArray[i])+parseInt(slottotal[i]);
                   }
               
               }
           }
       }else{
           $scope.totalArray=angular.copy(slottotal)
       }
      console.log("totalArray");
      console.log($scope.totalArray);
       }
       
       
       $scope.exportExcel = function(voyageNo,type){           
           
           
           if(true){  
               
               $scope.freightManifest1 = {
                       vesselId : '',
                       vesselName : '',
                       slotId : '',
                       slotAc : '',
                       subSlotCode:'',
                       pol : '',
                       pod : '',            
                       sectorName : '',      
                       mloId:'',
                       sailingFromDate:'',
                       sailingToDate:'',
                       voucherFromDate:'',
                       voucherToDate:'',
                       voyageNo : $stateParams.voyage,
                       sectorId : '',
                       invoiceNo:'',
                       quotation :'',
                       polList:[],
                       podList:[],
                       status:type
                       
                   };
               
               console.log("Freight Manifest after");
               
               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
               
               if(type=='freight'){
               
               $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
               
               $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;
               
               }
               else{
               
               $scope.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
               
               $scope.freightManifest1.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms;
               
               }
               
                
               $http.post('app/freightmanifest/excelexportPendingWpr',$scope.freightManifest1).success(function(data) {
                   if (data.success == true) {
                       if(data.dynamicConList1.length>0){
                           
                          //  $('#exportXl').remove();
                           if(type=='freight'){
                           $('.excel').append('<div id="exportXl"></div>');
                                   var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                               
                                  $('#exportXl').append(file);
                                  $("#tbExcelExport").bind('click', function() {
                                  });
                                  $('#tbExcelExport').simulateClick('click');
                                  
                           }else{
                                  
                                  $('.excel').append('<div id="exportXlPBL"></div>');
                                  var file='<a id="tbExcelExportbl" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                              
                                 $('#exportXlPBL').append(file);
                                 $("#tbExcelExportbl").bind('click', function() {
                                 });
                                 $('#tbExcelExportbl').simulateClick('click');
                                 
                            }
                           
                        /*   $("#freightManifestExcelLink").bind('click', function() {
                           });
                           $('#freightManifestExcelLink').simulateClick('click');
                        */   logger.logSuccess("Exported successfully!");
                       }
                       else{
                           logger.logError("Record not found!"); 
                       }
                   }else{
                       logger.logError("Failed to Export!..");
                   }
                   
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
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
       };
       

       

     });
