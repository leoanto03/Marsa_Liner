app.controller('QuotationListCtrl', function($scope,$stateParams,$rootScope,ngDialog, $http, $location, logger, utilsService, $state, sharedProperties, $window,validationService,toaster) {

	
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.add = function() {
        $state.go('app.sales.quotation.add',{tenantid:$stateParams.tenantid});
    };   
    $scope.editRow = function(quotation) {
        
		$location.url($stateParams.tenantid+'/quotation/edit?quotation='+quotation);

    };   
    
$scope.view = function(quotation) {
        
		$location.url($stateParams.tenantid+'/quotation/view?quotation='+quotation);

    };   
    $scope.getQuotationList=function(){
   
    $http.post($stateParams.tenantid+'/app/quotation/list').success(function(datas) {
		  if(datas.success==true){
			  $scope.rowCollection = datas.lQuotationBean;
			   
		  }else{
			  logger.logError(datas.message);
		  }
		}).error(function(data) {
			logger.logError("Please try again");
		});
 	
    }
    
    
    $scope.approveRow = function(quotation) {
    	 $http.post($stateParams.tenantid+'/app/quotation/approve', quotation).success(function(data) {
				if(data.success = true){
					logger.logSuccess('Quotation Approved Successfully.')
					$scope.getQuotationList();
				}else{
					if(data.message != null && data.message != ''){
						logger.logError(data.message)
					}else{
						logger.logError("Can't delete. Please try again.");
					}
				}
			});
    }
    
    $scope.getQuotationList();
	$scope.deleteRow = function(quotation) {
		 ngDialog.openConfirm().then(function() {
			 $http.post($stateParams.tenantid+'/app/quotation/delete', quotation).success(function(data) {
					if(data.success = true){
						logger.logSuccess('Quotation Deleted Successfully.')
						$scope.getQuotationList();
					}else{
						if(data.message != null && data.message != ''){
							logger.logError(data.message)
						}else{
							logger.logError("Can't delete. Please try again.");
						}
					}
				});
		 });
	};
  
});

app.controller('QuotationAddCtrl', function($scope,$stateParams,$rootScope, $filter,$http, $timeout,$location, logger, utilsService, $state, sharedProperties, $window,validationService,toaster) {
$scope.quotationTypeList=[];
$scope.customerList=[];
$scope.portList=[];
$scope.currencyList=[];
$scope.createQuote=false;

var bookingDate = $stateParams.bookingDate;
var mloCode = $stateParams.mloCode;
var lolId = $stateParams.lolId;
var lodId = $stateParams.lodId;
var bookingId= parseInt($stateParams.bookingId);

$scope.quotation={
		quotationDocUrl:'',
		dataOfIssues:'',
		customer:'',
		quotationType:'ONEOFF',
		tripNo:'',
		bookingId : '',
		createQuoteByBooking : false, 
		quotationportpair:[{id:0,pol:'',pod:'',currency:'',validFrom:'',validTill:'',currencyList:[],weightslab:[{wid:0,fromweight:0,toweight:28,charges:[]}]}]
}

//upload option
$rootScope.uploadDoc = function(element) {
	$scope.appfil = element.files[0];
}
$scope.appFileName = "";
$scope.appFilePath = "";
$rootScope.fileUpload = function() {
	var docfile = $scope.appfil;
	var fileExtension = docfile.name;
	var frmData = new FormData();
	frmData.append("file", docfile);
	frmData.append("fileName", "CN" + $scope.quotation.bookingId
			+ new Date().getTime());

	$scope.docfile = frmData;
	$.ajax({
		type : "POST",
		url : $stateParams.tenantid + "/app/quotation/uploadfiles",
		data : frmData,
		contentType : false,
		processData : false,
		success : function(result) {
			$scope.docFileName = result.docFileName;
			$scope.docFilePath = result.docPath;
			$scope.quotation.quotationDocUrl = result.docPath;
			if (result.success) {
				console.log("result is");
				logger.logSuccess("Document Uploaded Successfully");
			} else {
				logger.logError("Fail to Upload");
			}
		}
	});

};


if(bookingDate != '' && mloCode != '' && lolId != '' && lodId!= '' && bookingId != ''){
	$scope.quotation.quotationportpair[0].pol=lolId;
	$scope.quotation.quotationportpair[0].pod=lodId;	
}

$scope.checkundefined = function(value) {
    var invalid = false;
    if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
        invalid = true;
    }
    return invalid;

}

$scope.addslab=function(row,index){
	$scope.max = Math.max.apply(Math,row.weightslab.map(function(item){return item.wid;}));
    var len=row.weightslab.length-1;
    $scope.max=$scope.max+1;
    var json={
		wid:$scope.max,
		fromweight:row.weightslab[len].toweight+1,
		toweight:row.weightslab[len].toweight+2,
		charges:[]
	} 
  row.weightslab.push(json);
  len=row.weightslab.length-1;
  $timeout(function() {
	hideActivePapers(row.id+""+$scope.max, []);
  }, 1000);
}
$scope.addRow = function() {
 
	$scope.max = Math.max.apply(Math,$scope.quotation.quotationportpair.map(function(item){return item.id;}));
	$scope.max=$scope.max+1;
    var chargedata = 
    {id:$scope.max,pol:'',pod:'',currency:'',validFrom:'',validTill:'',currencyList:angular.copy($scope.currencylist),weightslab:[{wid:0,fromweight:0,toweight:28,charges:[]}]};
 
    if(bookingDate != '' && mloCode != '' && lolId != '' && lodId!= '' && bookingId != ''){
    	chargedata.pol=lolId;
    	chargedata.pod=lodId;	
    	chargedata.validFrom=bookingDate;
    }

    $scope.quotation.quotationportpair.push(chargedata);
    var len=$scope.quotation.quotationportpair.length-1;   
    $timeout(function() {
    	 hideActivePapers($scope.max+"0", []);
    }, 1000);
}
$scope.removeRow = function() {
    $scope.tablerow = [];
    angular.forEach($scope.quotation.quotationportpair, function(row, index) {
        var check = row.select;
        console.log(index);
        if (check == undefined || check == "") {
            $scope.tablerow.push(row);
        } else {

        }
    });
    $scope.quotation.quotationportpair = $scope.tablerow;
};

$scope.removeslab=function(wtIndex,quotationportpair,trIndex){
	
        $scope.tablerow = [];
        var selectedrow;
        var handsonremoveddata=[];
        angular.forEach(quotationportpair[trIndex].weightslab, function(row, index) {           
            if (row.select!=true) {
                $scope.tablerow.push(row);
               
            } else {
            	  
            }
           
        });
       
        angular.forEach($scope.tablerow, function(row, index) {      
        	if(index!=0){
        		$scope.tablerow[index].fromweight=$scope.tablerow[index-1].toweight+1;        	
        	}
        	
        });
       
        $scope.quotation.quotationportpair[trIndex].weightslab= $scope.tablerow;
        
        
       
}

$scope.doubleshowTable = function(wtIndex, trIndex) {
  

    var n = $("#handsondiv"+trIndex + wtIndex).css("display");

    if (n == 'none') {
        $("#handsondiv"+trIndex + wtIndex).css("display", "block");
        $scope.addindex = trIndex+""+wtIndex;
    } else if (n == 'block') {
        $("#handsondiv" +trIndex + wtIndex).css("display", "none");

    }

}

var today = new Date();
var dd = today.getDate();
var mm = today.getMonth() + 1;

var yyyy = today.getFullYear();
if (dd < 10) {
    dd = '0' + dd
}
if (mm < 10) {
    mm = '0' + mm
}
var today = dd + '/' + mm + '/' + yyyy;
$scope.quotation.dataOfIssues = today;

$scope.getQuotationType = function() {
    var  data = {};
    data["id"] = "CONTRACT";
    data["text"] = "Contract";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "ONGOING";
    data["text"] = "OnGoing";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "ONEOFF";
    data["text"] = "OneOff";
    $scope.quotationTypeList.push(data);  
    
    data = {};
    data["id"] = "TENDER";
    data["text"] = "Tender";
    $scope.quotationTypeList.push(data);
}
$scope.chargeList =[];
$scope.dropdown=function(){
	$scope.getQuotationType();
	$http.get($stateParams.tenantid+'/app/commonUtility/mlomaster').success(function(datas) {
	    $scope.customerList = datas.commonUtilityBean;
	  
	}).error(function(data) {

	});
	$http.get($stateParams.tenantid+'/app/commonUtility/getLocation').success(function(datas) {
	    $scope.portList = datas.commonUtilityBean;	    

	    if(bookingDate != '' && mloCode != '' && lolId != '' && lodId!= '' 
	    	&& bookingDate != undefined && mloCode != undefined && lolId != undefined && lodId!= undefined){
	    	$scope.createQuote=true;
//	    	$scope.quotation.dataOfIssues=bookingDate;
	    	$scope.quotation.customer=mloCode;
	    	$scope.quotation.bookingId=bookingId;
	    	$scope.quotation.quotationportpair[0].pol=lolId;
	    	$scope.quotation.quotationportpair[0].pod=lodId;
	    	$scope.quotation.quotationportpair[0].validFrom=bookingDate;
	    	
	    }

	}).error(function(data) {

	});
	$http.get($stateParams.tenantid+'/app/commonUtility/getChargeList').success(function(datas) {
	    $scope.chargeList = [];
	    angular.forEach(datas.commonUtilityBean, function(row, index) {                     
                $scope.chargeList.push(row.text);       
                hideActivePapers("00", []);
        });
	    
	}).error(function(data) {

	});
	$http.get($stateParams.tenantid+'/app/commonUtility/getCurrencyList').success(function(datas) {	  
		$scope.currencylist= angular.copy(datas.commonUtilityBean);
	    $scope.quotation.quotationportpair[0].currencyList=angular.copy($scope.currencylist);
	}).error(function(data) {

	});
	
}
$scope.editdata=function(quotation){
	
	
	$scope.getQuotationType();
	$http.post($stateParams.tenantid+'/app/quotation/getCustomer',$location.search().quotation).success(function(datas) {
	    $scope.customerList = datas.commonUtilityBean;
	  
	
	$http.post($stateParams.tenantid+'/app/commonUtility/getLocation').success(function(datas) {
	    $scope.portList = datas.commonUtilityBean;	   
	
	   
	$http.post($stateParams.tenantid+'/app/quotation/getCurrencyList',$location.search().quotation).success(function(datas) {	  
		$scope.currencylist=datas.commonUtilityBean;	   
		  $http.post($stateParams.tenantid+'/app/quotation/edit',$location.search().quotation).success(function(datas) {
			  if(datas.success==true){
				  $scope.quotation=datas.lQuotationBean[0];
				  $http.post($stateParams.tenantid+'/app/quotation/getChargeList',$location.search().quotation).success(function(datas) {
					    $scope.chargeList = [];
					    angular.forEach(datas.commonUtilityBean, function(row, index) {                     
				            $scope.chargeList.push(row.text);       
				          
				    });
				  angular.forEach($scope.quotation.quotationportpair, function(quotationportpair, index) {  
					    $scope.quotation.quotationportpair[index].currencyList=angular.copy($scope.currencylist);
					  angular.forEach(quotationportpair.weightslab, function(weightslab, index) {                    
				                
				            hideActivePapers(weightslab.id+""+weightslab.wid, weightslab.charges);
				    });      
			           
			    });	   
				  }).error(function(data) {

					});
			  }else{
				  logger.logError(datas.message);
			  }
			}).error(function(data) {
				logger.logError("Please try again");
			});
	
	}).error(function(data) {

	});
	}).error(function(data) {

	});
	}).error(function(data) {

	});
}


$scope.edit=false;
if(!$scope.checkundefined($location.search().quotation)){
	$scope.editdata($location.search().quotation);
	$scope.edit=true;

}else{
	$scope.edit=false;
	$scope.dropdown();
}


function hideActivePapers(index, handsondata) {

    var hot = $("#handson" + index).handsontable({
        data :handsondata,
        fillHandle : false,
        minSpareRows : 1,
        colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "D20", "D40" ],
        colWidths : [ 200, 100, 100, 100, 100, 100, 100 ],
        columns : [ {

            "data" : "type",
            "type" : 'autocomplete',
            "source" : $scope.chargeList,
            "strict" : false
        }, {
            "data" : "m20",
            "format" : "0.000",
            "type" : "numeric",
            "default" : 0.0
        }, {
            "data" : "m40",
            "format" : "0.000",
            "type" : "numeric"
        }, {
            "data" : "d20",
            "format" : "0.000",
            "type" : "numeric"
        }, {
            "data" : "d40",
            "format" : "0.000",
            "type" : "numeric"
        }  ],
        autoWrapRow : true,
        contextMenu : true,

        afterChange : function(changes, source) {

            if (source === 'convert')
                return;

            var r, g, b, hex, i = 0, len, value;
            if (changes != null) {
            	  ;
                value = changes[i][3];
                console.log(i);
                var columnHeader = changes[i][1];
                var rownum = changes[i][0];
                if (columnHeader == 'type' && changes.length == 1) {

                    if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                        $("#handson" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                        return;
                    }
                    if (changes[i][3] != changes[i][2]) {
                        var data = $("#handson" + index).handsontable('getData');

                        var vaild = false;
                        angular.forEach($scope.chargeList, function(handsondata, index) {

                            if (handsondata.trim() == changes[i][3].trim()) {
                                vaild = true;
                            }
                        });

                        if (!vaild) {
                            $("#handson" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                            logger.logError(changes[i][3] + " Charge Type not present in system");
                            return;
                        }
                        var evaild = true;
                        angular.forEach(data, function(handsondata, index) {
                            if (index != rownum) {
                                if (handsondata.type == changes[i][3]) {
                                    evaild = false;
                                }
                            }

                        });

                        if (!evaild) {
                            $("#handson" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                            logger.logError(changes[i][3] + " Already exists");
                            return;
                        }else{
                        	 for (var i = 1; i <= 6; i++) {
                                 $("#handson" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                             }
                        }

                       
                    }

                }

                if (columnHeader == "m20") {
                    $("#handson" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');                    

                }

                if (columnHeader == "d20") {
                    $("#handson" + index).handsontable("setDataAtCell", rownum, 4, 2 * value, 'convert');                    

                } 

            }

        }

    });

}
$scope.changecolor=function(id){
    $('#'+id+' .selectivityId').find('input').css("border-color", "red");;

}
$scope.clearcolor=function(id){
    $('#'+id+' .selectivityId').find('input').css("border-color", "#e8dddd");;

}

$scope.checkValidation = function() {

    var alertmsg = "<ui><h4>Please fill the required fields</h4>";
    var msg = "";
    if ($scope.checkundefined($scope.quotation.customer)) {
        msg = msg + "<li>CUSTOMER :Field is required.</li>";         
        $scope.changecolor('customer_id');
    }else{
    	$scope.clearcolor('customer_id');
    }
    if ($scope.checkundefined($scope.quotation.quotationType)) {
        msg = msg + "<li>QUOTATION TYPE :Field is required.</li>";
        $scope.changecolor('quotationType_id');
    }else{
    	$scope.clearcolor('quotationType_id');
    }
 
    angular.forEach($scope.quotation.quotationportpair, function(chargesDetail, index) {     
        if ($scope.checkundefined(chargesDetail.pol)) {
            msg = msg + "<li>Row :" + (index + 1) + "# LOL :Field is required.</li>";
            $scope.changecolor('pol'+index);
        }else{
        	$scope.clearcolor('pol'+index);
        }
        if ($scope.checkundefined(chargesDetail.pod)) {
            msg = msg + "<li>Row :" + (index + 1) + "# LOD :Field is required.</li>";
            $scope.changecolor('pod'+index);
        }else{
        	$scope.clearcolor('pod'+index);
        }
        if ($scope.checkundefined(chargesDetail.currency)) {
            msg = msg + "<li>Row :" + (index + 1) + "# CURRENCY :Field is required.</li>";
            $scope.changecolor('currency'+index);
        }else{
        	$scope.clearcolor('currency'+index);
        }
        if ($scope.checkundefined(chargesDetail.validFrom)) {
            msg = msg + "<li>Row :" + (index + 1) + "# VALID FROM :Field is required.</li>";
            $scope.changecolor('validFrom'+index);
            $('#validFrom'+index).find('input').css("border-color", "red");

        }  else{
        	$('#validFrom'+index).find('input').css("border-color", "#e8dddd");
        }
        if ($scope.checkundefined(chargesDetail.validTill)) {
            msg = msg + "<li>Row :" + (index + 1) + "# VALID TILL :Field is required.</li>";
        }         
        angular.forEach(chargesDetail.weightslab, function(weightslab, windex) {     
        	if(windex!=0){
        	 if ($scope.checkundefined(weightslab.fromweight)) {
                 msg = msg + "<li>Row :" + (windex + 1) + "# FROM WEIGHT :Field is required.</li>";
                 $('#fromweight'+index+windex).css("border-color", "red");
             } else{
            	 $('#fromweight'+index+windex).css("border-color", "#e8dddd");
             } if ($scope.checkundefined(weightslab.toweight)) {
                 msg = msg + "<li>Row :" + (windex + 1) + "# TO WEIGHT :Field is required.</li>";
                 $('#toweight'+index+windex).css("border-color", "red");
             } else{
            	 $('#toweight'+index+windex).css("border-color", "#e8dddd");
             }
        	}
        
           var charges=  $("#handson" + chargesDetail.id+weightslab.wid).handsontable("getData");
           console.log(charges);
       	$scope.quotation.quotationportpair[index].weightslab[windex].charges=charges;
             angular.forEach(charges, function(c, cwindex) {     
            	 if(cwindex==0){
            		 if ($scope.checkundefined(c.type) && ($scope.checkundefined(c.m20) || c.m20==0) 
            				 &&  ($scope.checkundefined(c.m40)  || c.m40==0 )
            								 &&  ($scope.checkundefined(c.d20) || c.d20==0) &&  
            								 ($scope.checkundefined(c.d40) || c.d40==0)) {
            			  msg = msg + "<li>Row :" + (windex + 1) + "# :Please add the charges.</li>";
            	 }else{
            		if( ($scope.checkundefined(c.m20) || c.m20==0) 
    				 &&  ($scope.checkundefined(c.m40)  || c.m40==0 )
    								 &&  ($scope.checkundefined(c.d20) || c.d20==0) &&  
    								 ($scope.checkundefined(c.d40) || c.d40==0)){
            			  msg = msg + "<li>Row :"(index + 1) + " Changes" + (windex + 1) + "# :Please add the M20,M40,D20 or D40 rate.</li>";
            			
            		}
            	 }
            	 }
             });
        });
        
        
    });
    alertmsg = alertmsg + msg + "</ui>";
    if ($scope.checkundefined(msg)) {
        return '';
    } else {
        return alertmsg;
    }

}
$scope.submit=function(){
	console.log($scope.quotation);
	var msg=$scope.checkValidation();
	if(!$scope.checkundefined(msg)){
		logger.logError(msg);
	}else{
		if($scope.createQuote){
			$scope.quotation.createQuoteByBooking = true;
		}
		//if(($scope.quotation.quotationDocUrl!=null)&&($scope.quotation.quotationDocUrl!=undefined)&&($scope.quotation.quotationDocUrl!="")){
		$http.post($stateParams.tenantid+'/app/quotation/save',$scope.quotation).success(function(datas) {
			  if(datas.success==true){
				  logger.logSuccess(datas.message);
				  if($scope.createQuote){
					  $state.go('app.salesmarketing.booking.list',{tenantid:$stateParams.tenantid});
				  }
				  else{
					  $state.go('app.sales.quotation.list',{tenantid:$stateParams.tenantid});
				  }
			        

			  }else{
				  logger.logError(datas.message);
			  }
			}).error(function(data) {
				logger.logError("Please try again");
			});
//		}
//    	else {
//    		logger.logError('Please Upload File');
//
//    	}
	}
	
	
}
$scope.submitupdate=function(){
	console.log($scope.quotation);
	var msg=$scope.checkValidation();
	if(!$scope.checkundefined(msg)){
		logger.logError(msg);
	}else{
		$http.post($stateParams.tenantid+'/app/quotation/update',$scope.quotation).success(function(datas) {
			  if(datas.success==true){
				  logger.logSuccess(datas.message);
			        $state.go('app.sales.quotation.list',{tenantid:$stateParams.tenantid});

			  }else{
				  logger.logError(datas.message);
			  }
			}).error(function(data) {
				logger.logError("Please try again");
			});
	}
	
	
}
$scope.cancel=function(){
	$state.go('app.sales.quotation.list',{tenantid:$stateParams.tenantid});
}

	
});

app.controller('quotationtableCtrl', function($scope, $http, $filter, logger,$stateParams) {
	  $scope.$watch('quotation.quotationportpair[trIndex].pol', function(newValue, oldValue) {
		  if (newValue != '' && newValue != undefined) {
			  var pod = $scope.quotation.quotationportpair[$scope.$index].pod;
			  if (!$scope.checkundefined(pod)) {
				  if (pod == newValue) {
	                    $scope.quotation.quotationportpair[$scope.$index].pol = '';
	                    logger.logError("Please select different LOL and LOD");
	                    return false;
	                }else{	                	
	                	 if ($scope.checkundefined($scope.quotation.quotationportpair[$scope.$index].currency)) {                		 
	                	var obj={
	                			pol:newValue,
	                			pod:pod
	                	}
	                	$http.post($stateParams.tenantid+'/app/quotation/getPortPairCurrency',obj).success(function(datas) {	
	                		var portpaircurrency =datas.commonUtilityBean[0].id;
	                		if (!$scope.checkundefined(portpaircurrency)) {
		                		$scope.quotation.quotationportpair[$scope.$index].currency=portpaircurrency;   

	                		}
	                	}).error(function(data) {
	        				logger.logError("Please try again");
	        			});
	                }
	                }
			  }
		  }
	  });
	  $scope.$watch('quotation.quotationportpair[trIndex].pod', function(newValue, oldValue) {
		  if (newValue != '' && newValue != undefined) {
			  var pol = $scope.quotation.quotationportpair[$scope.$index].pol;
			  if (!$scope.checkundefined(pol)) {
				  if (pol == newValue) {
	                    $scope.quotation.quotationportpair[$scope.$index].pod = '';
	                    logger.logError("Please select different LOL and LOD");
	                    return false;
	                }else{	                	
	                	 if ($scope.checkundefined($scope.quotation.quotationportpair[$scope.$index].currency)) {                		 
	 	                	var obj={
	 	                			pol:pol,
	 	                			pod:newValue
	 	                	}
	 	                	$http.post($stateParams.tenantid+'/app/quotation/getPortPairCurrency',obj).success(function(datas) {	
	 	                		var portpaircurrency =datas.commonUtilityBean[0].id;
	 	                		if (!$scope.checkundefined(portpaircurrency)) {
	 		                		$scope.quotation.quotationportpair[$scope.$index].currency=portpaircurrency;   

	 	                		}
	 	                	}).error(function(data) {
	 	        				logger.logError("Please try again");
	 	        			});
	 	                }
	 	                }
			  }
		  }
	  });
	  
	  $scope.$watch('quotation.quotationportpair[trIndex].validFrom', function(newValue, oldValue) {
		  if (newValue != '' && newValue != undefined) {
			  var validTill = $scope.quotation.quotationportpair[$scope.$index].validTill;
			  if (!$scope.checkundefined(validTill)) {		
				  var till=validTill.split("/");
				  var from=newValue.split("/");				  
					  if ((new Date(till[2], till[1], till[0]).getTime()) < (new Date(from[2], from[1], from[0]).getTime())) {
	                    $scope.quotation.quotationportpair[$scope.$index].validFrom = '';
	                    logger.logError("Valid From should be less than the Valid Till");
	                    return false;
	                }
			  }
		  }
	  });
	  
	  $scope.$watch('quotation.quotationportpair[trIndex].validTill', function(newValue, oldValue) {
		  if (newValue != '' && newValue != undefined) {
			  var validFrom = $scope.quotation.quotationportpair[$scope.$index].validFrom;
			  if (!$scope.checkundefined(validFrom)) {		
				  var till=newValue.split("/");
				  var from=validFrom.split("/");				  
					  if ((new Date(till[2], till[1], till[0]).getTime()) < (new Date(from[2], from[1], from[0]).getTime())) {
	                    $scope.quotation.quotationportpair[$scope.$index].validTill = '';
	                    logger.logError("Valid Till should be greater than the Valid From");
	                    return false;
	                }
			  }
		  }
	  });
});
