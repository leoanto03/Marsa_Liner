'use strict';

app.controller('salesmeetingListListCtrl', function($scope, $rootScope, $http, $location, logger,
        utilsService,$state,sharedProperties,$window,validationService,toaster,$stateParams) {	
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.showperiod = false;
	$scope.shwDate = false;
	
    $scope.serchBean={
    		fromDate:'',
    		toDate:'',
    		customer:'',
    		assignedName:'',
    		category : 'month',
    		monItem : '',
    		qtrItem : '',
    		weekList:'',
    		year : '',
    		category1 : 'Yearly Meeting Report',
    		countryId:''
    }
    $scope.assignList=[];
    
    
    var dteNow = new Date();
	var intYear = dteNow.getFullYear();
	$scope.yL = [];
	var yrList = [];
	for (var i = 0; i < 7; i++) {
		yrList[i] = intYear;
		intYear = intYear - 1;
	}
	$scope.yL = [];

	angular.forEach(yrList, function(value, key) {
		var i = "" + value + "";
		var t = "" + value + "";
		$scope.yL1 = {
			id : i,
			text : t
		}
		$scope.yL.push($scope.yL1);
	})
	$scope.shwMonth = false;
	$scope.shwQuarter = false;
	$scope.monList = [ {
		id : '01',
		text : 'January'
	}, {
		id : '02',
		text : 'February'
	}, {
		id : '03',
		text : 'March'
	}, {
		id : '04',
		text : 'April'
	}, {
		id : '05',
		text : 'May'
	}, {
		id : '06',
		text : 'June'
	}, {
		id : '07',
		text : 'July'
	}, {
		id : '08',
		text : 'August'
	}, {
		id : '09',
		text : 'September'
	}, {
		id : '10',
		text : 'October'
	}, {
		id : '11',
		text : 'November'
	}, {
		id : '12',
		text : 'December'
	}, ];
	$scope.weekList = [ {
		id : '1',
		text : 'Week 1'
	}, {
		id : '2',
		text : 'Week 2'
	}, {
		id : '3',
		text : 'Week 3'
	}, {
		id : '4',
		text : 'Week 4'
	}, {
		id : '5',
		text : 'Week 5'
	}, {
		id : '6',
		text : 'Week 6'
	}, {
		id : '7',
		text : 'Week 7'
	}, {
		id : '8',
		text : 'Week 8'
	}, {
		id : '9',
		text : 'Week 9'
	}, {
		id : '10',
		text : 'Week 10'
	}, {
		id : '11',
		text : 'Week 11'
	}, {
		id : '12',
		text : 'Week 12'
	},{
		id : '13',
		text : 'Week 13'
	},{
		id : '14',
		text : 'Week 14'
	}, {
		id : '15',
		text : 'Week 15'
	}, {
		id : '16',
		text : 'Week 16'
	}, {
		id : '17',
		text : 'Week 17'
	}, {
		id : '18',
		text : 'Week 18'
	}, {
		id : '19',
		text : 'Week 19'
	}, {
		id : '20',
		text : 'Week 20'
	}, {
		id : '21',
		text : 'Week 21'
	},{
		id : '22',
		text : 'Week 22'
	}, {
		id : '23',
		text : 'Week 23'
	}, {
		id : '24',
		text : 'Week 24'
	}, {
		id : '25',
		text : 'Week 25'
	}, {
		id : '26',
		text : 'Week 26'
	}, {
		id : '27',
		text : 'Week 27'
	}, {
		id : '28',
		text : 'Week 28'
	}, {
		id : '29',
		text : 'Week 29'
	}, {
		id : '30',
		text : 'Week 30'
	}, {
		id : '31',
		text : 'Week 31'
	}, {
		id : '32',
		text : 'Week 32'
	}, {
		id : '33',
		text : 'Week 33'
	}, {
		id : '34',
		text : 'Week 34'
	}, {
		id : '35',
		text : 'Week 35'
	}, {
		id : '36',
		text : 'Week 36'
	}, {
		id : '37',
		text : 'Week 37'
	}, {
		id : '38',
		text : 'Week 38'
	}, {
		id : '39',
		text : 'Week 39'
	}, {
		id : '40',
		text : 'Week 40'
	}, {
		id : '41',
		text : 'Week 41'
	}, {
		id : '42',
		text : 'Week 42'
	}, {
		id : '43',
		text : 'Week 43'
	}, {
		id : '44',
		text : 'Week 44'
	}, {
		id : '45',
		text : 'Week 45'
	}, {
		id : '46',
		text : 'Week 46'
	}, {
		id : '47',
		text : 'Week 47'
	}, {
		id : '48',
		text : 'Week 48'
	}, {
		id : '49',
		text : 'Week 49'
	}, {
		id : '50',
		text : 'Week 50'
	}, {
		id : '51',
		text : 'Week 51'
	}, {
		id : '52',
		text : 'Week 52'
	}, {
		id : '53',
		text : 'Week 53'
	},];
	$scope.qtrList = [ {
		id : '01',
		text : 'Quarter 1 ( Jan- Mar)'
	}, {
		id : '02',
		text : 'Quarter 2 ( Apr-Jun)'
	}, {
		id : '03',
		text : 'Quarter 3 ( Jul-Sep)'
	},{
		id : '04',
		text : 'Quarter 4 ( Oct-Dec)'
	} ];
	
	
	$scope.$watchCollection('serchBean.category1',
			function(newValue, oldValue) {
				if ($scope.serchBean.category1 != ""
						&& $scope.serchBean.category1 != undefined) {
					if ($scope.serchBean.category1 == 'Monthly Meeting Report') {
						$scope.showperiod = true;
						$scope.shwDate = false;
						$scope.shwYear = false;
						$scope.showqtr = false;
						$scope.showeek = false;
						
					} else if ($scope.serchBean.category1 == 'By Date Meeting Report') {
						$scope.showperiod = false;
						$scope.shwDate = true;
						$scope.shwYear = false;
						$scope.showqtr = false;
						$scope.showeek = false;
					}
					 else if ($scope.serchBean.category1 == 'Yearly Meeting Report') {
							$scope.showperiod = false;
							$scope.shwDate = false;
							$scope.shwYear = true;
							$scope.showqtr = false;
							$scope.showeek = false;
						}
					 else if ($scope.serchBean.category1 == 'Quarterly Meeting Report') {
							$scope.showperiod = false;
							$scope.shwDate = false;
							$scope.shwYear = false;
							$scope.showqtr = true;
							$scope.showeek = false;
							$scope.serchBean.monItem = '';
							$scope.serchBean.qtrItem = '';
						}
					 else if ($scope.serchBean.category1 == 'Weekly Meeting Report') {
							$scope.showperiod = false;
							$scope.shwDate = false;
							$scope.shwYear = false;
							$scope.showqtr = false;
							$scope.showeek = true;
							$scope.serchBean.monItem = '';
							$scope.serchBean.qtrItem = '';
						}
					
					 else if ($scope.serchBean.category1 == 'By Location Date Report') {
							$scope.showperiod = false;
							$scope.shwDate = false;
							$scope.shwYear = false;
							$scope.showqtr = false;
							$scope.showeek = false;
							$scope.shwLocation = true;
						}

				}

			});
	$scope.$watchCollection('serchBean.category',
			function(newValue, oldValue) {
				if ($scope.serchBean.category != ""
						&& $scope.serchBean.category != undefined) {
					if ($scope.serchBean.category == 'month') {
						$scope.shwMonth = true;
						$scope.shwQuarter = false;
						$scope.serchBean.monItem = '';
						$scope.serchBean.qtrItem = '';
					} else if ($scope.serchBean.category == 'quarter') {
						$scope.shwQuarter = true;
						$scope.shwMonth = false;
						
						

					}

				}

			});
	

	$scope.prcInvList = [];
	$scope.salcInvList = [];
	$scope.totl = [];
	$scope.$watchCollection('[serchBean.category,serchBean.monItem]', function(
			newValue, oldValue) {
		if ($scope.serchBean.category != "" && $scope.serchBean.category != undefined
				&& $scope.serchBean.monItem != ""
				&& $scope.serchBean.monItem != undefined) {
			//$scope.select.qtrItem = '';

		}

	});

	$scope.$watchCollection('[serchBean.category,serchBean.qtrItem]', function(
			newValue, oldValue) {
		if ($scope.serchBean.category != "" && $scope.serchBean.category != undefined
				&& $scope.serchBean.qtrItem != ""
				&& $scope.serchBean.qtrItem != undefined) {
			//$scope.select.monItem = '';
		}

	});
	
	$http.post($stateParams.tenantid+'/api/company/countrylist').success(function(data) {
		$scope.countryList=data;
  });
	
	$http.get(
			$stateParams.tenantid
					+ '/salesPlan/getSelectivity').success(
			function(datas) {
				$scope.assignList = datas.selectivitybeanAgent;
			})
    $scope.crmSalesRptList=[];
    $scope.showCstmr=true;
    $scope.showAssign=true;
    $scope.getCRMSalesRpt=function(crmReportForm){
    	$scope.crmSalesRptList=[];
    	if (new validationService().checkFormValidity(crmReportForm)) {
    		var frmDate = $scope.serchBean.fromDate;
            var toDate = $scope.serchBean.toDate;
            frmDate = frmDate.split("/");
            frmDate = new Date(frmDate[2], frmDate[1]-1, frmDate[0]);
            toDate = toDate.split("/");
            toDate = new Date(toDate[2], toDate[1]-1, toDate[0]);
            
            if(frmDate>toDate){
                logger.logError(" To Date should be greater than or Equal to  From Date");
                return ;
            }
            if($scope.serchBean.assignedName!=""){    
		$http.post($stateParams.tenantid+'/app/salesMeetingReport/getCRMSalesReport',$scope.serchBean)
		.success(function(data) {
			$scope.crmSalesRptList=data.crmSalesRptList;
			if($scope.crmSalesRptList.length==0){
				logger.logError("No Record Found");	
			}
			/*if($scope.serchBean.customer != '' && $scope.serchBean.customer!=undefined){
				 $scope.showCstmr=true;
			}else{
				$scope.showCstmr=false;
			}*/
			if($scope.serchBean.assignedName != '' && $scope.serchBean.assignedName!=undefined){
				 $scope.showAssign=false;
			}else{
				$scope.showAssign=true;
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
            }
            else if($scope.serchBean.countryId!=""){    
        		$http.post($stateParams.tenantid+'/app/salesMeetingReport/getCRMSalesReport',$scope.serchBean)
        		.success(function(data) {
        			$scope.crmSalesRptList=data.crmSalesRptList;
        			if($scope.crmSalesRptList.length==0){
        				logger.logError("No Record Found");	
        			}
        			
        			if($scope.serchBean.assignedName != '' && $scope.serchBean.assignedName!=undefined){
        				 $scope.showAssign=false;
        			}else{
        				$scope.showAssign=true;
        			}
        		}).error(function(data) {
        			logger.logError("Error Please Try Again");
        		});
                    }
            
            
            else{
            	logger.logError("Select Sales Person");
            }
		
	}else {
		toaster
		.pop('error',"Please fill the required fields",logger.getErrorHtmlNew($scope.crmReportForm.$validationSummary),5500, 'trustedHtml');
     }
   }
        $scope.checkValidation = function() {

    	  	    var alertmsg = "<ui><h4>Please fill the required fields</h4>";
    	  	    var msg = "";
    	  	  /*  if ($scope.checkundefined($scope.quotation.commodity)) {
    	  	        msg = msg + "<li>Commodity:Field is required.</li>";         
    	  	        $scope.changecolor('commodity');
    	  	    }else{
    	  	    	$scope.clearcolor('commodity');
    	  	    }*/
    	  	   
    	  
    	  	 alertmsg = alertmsg + msg + "</ui>";
      	    if ($scope.checkundefined(msg)) {
      	        return '';
      	    } else {
      	        return alertmsg;
      	    }
       }
    $scope.reset=function(){
    	$scope.serchBean={
        		fromDate:'',
        		toDate:'',
        		customer:'',
        		assignedName:'',
        		category : 'month',
        		monItem : '',
        		qtrItem : '',
        		year : '',
        		category1 : ''
        }
    }
    
    
    $scope.excel = function(serchBean) {

       
       
       
        $http.post($stateParams.tenantid+"/app/salesMeetingReport/generateExcel", $scope.serchBean).success(function(response) {

            $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/SalesCallReport.xls" download="SalesCallReport.xls"></a>');
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(result) {
            logger.logError("Error Please Try Again");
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

    }
    
    $scope.print = function(serchBean){
        
        console.log("Sales Meeting")
        var url = $stateParams.tenantid+'/app/salesMeetingReport/printSalesMeeting?category1=' + serchBean.category1 + '&category=' 
        + serchBean.category + '&fromDate=' + serchBean.fromDate + '&toDate=' + serchBean.toDate 
        + '&monItem=' + serchBean.monItem + '&qtrItem=' + serchBean.qtrItem 
        + '&year=' + serchBean.year + '&customer=' + serchBean.customer + '&weekList=' + serchBean.weekList + '&assignedName=' + serchBean.assignedName + '&countryId=' + serchBean.countryId;
        var wnd = window
		.open(
				url,
				'HISERP',
				'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');        
        wnd.print();   
     }
    
});