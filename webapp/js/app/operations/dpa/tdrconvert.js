'use strict';


app.filter('sumByKey', function () {
    return function (data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += isNaN(parseFloat(data[i].objTdrConvertBean[key]))?0:parseFloat(data[i].objTdrConvertBean[key]);
        }

        return sum;
    };
});

app.controller('tdrconvertCtrl', function($scope, validationService,toaster,$rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
	
	$scope.portmsg = {
			voyage : '',
			vessel : '',
			pol : '',
			pod : '',
			containerNo : ''
		}
	$scope.search = {}
	$scope.voyageList=[];
	$scope.tmpErrorFilePath = '';
	$scope.tmpErrorFileName = '';
	$scope.queryBy = 'mlo'
	    $scope.vesselList=[];
	$scope.$watch('portmsg.vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode='+ newValue).success(function(datas) {
				$scope.voyageList = datas;

			}).error(function(data) {

			});
		} else {
			$scope.portmsg.voyage = '';
			$scope.voyageList = [];
			$scope.portmsg.pol = '';
			$scope.portmsg.pod = '';
			$scope.portList = [];
		}
	});
	$scope.changeSearch = function(queryBy) {
		$scope.search = {};

	}
	$scope.$watch('portmsg.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.post('app/portmsg/voyageport', newValue).success(function(datas) {
				$scope.portList = datas.commonUtilityBean;

			}).error(function(data) {

			});
		} else {
			$scope.portmsg.pol = '';
			$scope.portmsg.pod = '';
			$scope.portList = [];
		}
	});

	$scope.rowdata = [];
	$scope.mloList = [];
	$scope.slotList = [];
	  $scope.submit =function(){
	        if (new validationService().checkFormValidity($scope.tdrcovertForm)) {
	            $scope.submitfun($scope.portmsg);
	        } else {
	            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.tdrcovertForm.$validationSummary), 5500, 'trustedHtml');
	        }
	    }
	  
	$scope.submitfun = function(portmsg) {

		$http.post('app/portmsg/searchData',$scope.portmsg).success(function(datas) {
			$scope.rowdata = datas.lPortMsgBean;
			$scope.mloList = datas.lPortMsgBean[0].mloList

		}).error(function(data) {

		});
	}
	
	
	$scope.dropdown = function() {
	    //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
	
	}
	$scope.dropdown();

	  $scope.submit =function(){
	        if (new validationService().checkFormValidity($scope.tdrcovertForm)) {
	            $scope.submitfun($scope.portmsg);
	        } else {
	            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.tdrcovertForm.$validationSummary), 5500, 'trustedHtml');
	        }

	  }
	$scope.rowdata=[];
	$scope.submitfun = function(portmsg) {

		$http.post('app/tdrConvert/searchData', $scope.portmsg).success(function(datas) {
			$scope.rowdata = datas.lTdrConvertResultBean;
			if($scope.rowdata.length==1){
			    if($scope.rowdata[0].success ==false){
					logger.logError($scope.rowdata[0].message);
					$scope.rowdata=[];
			}}
			$scope.tmpErrorFilePath=angular.copy(datas.code);
			$scope.tmpErrorFileName=angular.copy(datas.type);
			
			console.log($scope.rowdata);
		}).error(function(data) {

		});
	}
	$scope.oogslotdiff=[];
	$scope.convertTotdr =function(){
	    $scope.data=[];
		  var s1 = "";
		 s1 += "<h6>Please check below errors</h6>";
	        "<ul>"
	        var error = [];
	        var i=0;
	        
		 angular.forEach($scope.rowdata, function(bean, idx) {
		     $scope.data.push(bean.objTdrConvertBean);
             if(bean.success == false){           	 
                 if(bean.objTdrConvertBean.tdrcovertflag =='Y'){
                     s1 = "<li>"+bean.message+"</li>";
                     error.push(""+i++);
                 }else{
                     s1 += "<li>"+bean.message+"</li>";
                     error.push(""+i++);
                 }
            	 
             }
         });
		 
		 if (error.length > 0) {
			 s1 += "</ul>"
	            logger.logError(s1);
	            
	          $('#tdrConvertErr').remove();
	          $('#exporttdrcnvrterr').append('<a id="tdrConvertErr" stype="display:none" href="' + $scope.tmpErrorFilePath + '" download="' + $scope.tmpErrorFileName + '"></a>');
              $("#tdrConvertErr").bind('click', function() {
              });
              $('#tdrConvertErr').simulateClick('click');

	        }else if(error.length == 0){
	            $scope.oogslotdiff=[];
	            angular.forEach($scope.rowdata, function(bean, idx) {
	                if(Number(bean.objTdrConvertBean.bookSlotLoss) != Number(bean.objTdrConvertBean.slotLoss)) {
	                    $scope.oogslotdiff.push(bean);
	                }
	            })
	            
	            ngDialog.openConfirm({template: 'myModalContent.html',
	                scope: $scope //Pass the scope object if you need to access in the template
	              }).then(
	                  function(value) {
	                      $scope.obj={
	                              lTdrConvertBean: $scope.data
	                      }
	                      $http.post('app/tdrConvert/covertToTdr',  $scope.obj).success(function(datas) {
	                          
	                          $scope.resultDatasucce=datas;
	                          
	                          if(datas.success==false){
	                              logger.logError(datas.message);
	                            
	                            	 $('#tdrConvertErr').remove();
	                                 $('#exporttdrcnvrterr').append('<a id="tdrConvertErr" stype="display:none" href="' + result.code + '" download="' + result.type + '"></a>');
               						 $("#tdrConvertErr").bind('click', function() {
               						 });
              						 $('#tdrConvertErr').simulateClick('click');
	                           }else if(datas.success==true){
	                              logger.logSuccess($scope.resultDatasucce.message);
	                              $scope.rowdata=[];
	                              if($scope.oogslotdiff!=undefined && $scope.oogslotdiff.length>0){
	                              ngDialog.openConfirm({template: 'myOOGSlot.html',
	                                  scope: $scope //Pass the scope object if you need to access in the template
	                                }).then(
	                                );
	                              }
	                           }
	                          
	                      }).error(function(data) {

	                      });
	                  },
	                  function(value) {
	                    
	                  }
	              );
	            
	       
	          
	            
	        	 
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
	
	$scope.convertToSlot=function(){
	   
	    $('#convertslot').attr('disabled',true);
	    $http.post('app/tdrConvert/covertSlot', $scope.portmsg).success(function(datas) {
	        if(datas.success==false){
                logger.logError(datas.message);
                $('#convertslot').attr('disabled',false);
            }else if(datas.success==true){
                logger.logSuccess(datas.message);
                $('#convertslot').attr('disabled',false);
            }
        }).error(function(data) {

        });
	}
	

	
});


    
