
'use strict';
app.controller('TransQuotViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter,utilsService,$stateParams) {    
		var quotation=$stateParams.quotation;
		console.log(quotation);
		$scope.lTransQuotobj=[];
		$scope.companydetails={};
		$scope.jvtariffList = [];
	    $scope.userId ='';
	    $http.post('app/dashboard/getUserObj').success(function(datas){
	        $scope.userId = datas.userId;
	    }).error(function(datas) {
	    });
	    $http.get('app/commonUtility/companyName').success(function(datas) {
	        $scope.companydetails = datas;
	        
	    }).error(function(datas) {
	    });
	    $scope.downloadNewFile = function(id) {
	        $("#tbnewExport"+id).bind('click', function() {
	            //  alert('clicked');

	        });
	        $("#tbnewExport"+id).simulateClick('click');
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
		$http.post('app/TransQuotSel/getQuotationDetails',
				quotation).success(function(data) {
					 console.log(data);
						$scope.lTransQuotobj=data.lTransQuotBean;
						$scope.jvtariffList = data.lTransQuotBean[0].charges[0].chargesDetails[0].jvQuot;
				  }).error(function(data) { 
					  logger.logError("Error Please Try Again");
				  });
		

		   $scope.print = function() {
		        var url = 'app/TransQuotSel/print?quotationNo=' + quotation;
		        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		        wnd.print();
		    }
		   
        $scope.cancel = function() {
         $location.path("/transhQuotList/list" ).search({'quotationNo': $stateParams.quotation} , {}, { reload: true });
            
         //   $location.path("/quotation/list").search({'quotationNo': $stateParams.quotation});

        };
        
      
        
        $scope.saveas=function(){
            $location.path("/transhQuotList/copy/"+quotation , {}, { reload: true });
        }
        
	$scope.saveAsRR = function() {
			$location.path("/tscustRateRequest/copy/" + quotation);
	}

	});
