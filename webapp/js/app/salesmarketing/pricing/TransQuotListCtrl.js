
'use strict';
app.controller('TransQuotListCtrl', function($scope, $rootScope, $http, logger, $timeout, $log,$controller,$stateParams,$state, $localStorage,ngDialog, $modal, $location, $filter, utilsService,$window,TransQuotService) {

        $scope.custCategoryList= [];
		$scope.quotation = [];
		$scope.dataLoopCount = 0;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.updatedData = [];
		$scope.rowCollection = [];
		$scope.displayedCollection = [];
		$scope.itemsByPage = 150;
		$scope.mlomaster = [];
		$scope.termsofshipmentList=[];
		$scope.transQuot = {
			quotationNo : '',
			mloshtname : '',
			validFrom : '',
			pod : '',
			pol : '',
			mlo : '',
			validTo : '',
			termsofshipment:'',
			isactive:true,
			 holdRls:'',
             qpp_id:'',
            poliso : '',
			podiso : '',
            verifyflag:'',
            prmoc:false,
            validCreated : '',
            custCategory:''
		};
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
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.generateSel('pol_id');
    $scope.generateSel('pod_id');
    $scope.generateSel('poliso_id');
    $scope.generateSel('podiso_id');
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
		 $('#quotationNo').selectivity({
		        ajax : {
		            url : 'app/TransQuotSel/getQuotation',
		            dataType : 'json',
		            minimumInputLength : 3,
		            quietMillis : 250,
		            params : function(term, offset) {
		                if(!isNaN(Number(term)) || term.length<=20){
		                    return {
	                            quotation : term,
	                            page : 1 + Math.floor(offset / 30)
	                        };
		                 }else{
		                    
		                 }
		              
		            },
		            processItem : function(item) {
		                return {
		                    id : item.id,
		                    text : item.text
		                };
		            },
		            results : function(data, offset) {
		                return {
		                    results : data,
		                    more : (offset + data.length > data.total_count)
		                };
		            }
		        },
		        allowClear : true,
		        placeholder : ' ',
		        showSearchInputInDropdown : false,
		        templates : {
		            resultItem : function(item) {
		                return (
		                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
		                        );
		            }
		        }
		    });

		    $('#quotationNo').on('selectivity-selected', function(obj) {
		        $scope.transQuot.quotationNo = obj.id;
		    });
		    $('#quotationNo').find(':text').blur(function() {
		        var value = $(this).val();
		        if(!angular.isDefined(value)){
		            $scope.transQuot.quotationNo = '';
		        }
		    });
		    
		    
		    
		    /** ********Hold,Release functions******** */
	$scope.holdbutton = function(quotation, qpp_id, index) {
		var isOpenModal = true;
		$scope.transQuot.quotationNo = quotation;
		$scope.transQuot.qpp_id = qpp_id;
		$scope.transQuot.holdRls = 'H';
		$scope.index = index;

		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
				scope: $scope,
				template: 'popupctrl',
				controller: $controller('popupctrcheckctrl', {
					$stateParams: $stateParams,
					$scope: $scope,
					$timeout: $timeout,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window
				}),
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: false
			});
		}

	}

	$scope.relsbutton = function(quotation, qpp_id, index) {
		var isOpenModal = true;
		$scope.transQuot.quotationNo = quotation;
		$scope.transQuot.qpp_id = qpp_id;
		$scope.transQuot.holdRls = 'R';
        $scope.index = index;
        
		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
				scope: $scope,
				template: 'releasectrl',
				controller: $controller('popupctrcheckctrl', {
					$stateParams: $stateParams,
					$scope: $scope,
					$timeout: $timeout,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window
				}),
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: false
			});
		}

	}
		 $scope.resetData = function() {
		     $scope.transQuot = {
		             quotationNo : '',
		             mloshtname : '',
		             validFrom : '',
		             pod : '',
		             pol : '',
		             mlo : '',
		             validTo : '',
		             termsofshipment:'',
		             isactive:true,
		             podiso : '',
                     poliso : '',
                     verifyflag:'',
                     prmoc:false,
                     validCreated : '',
		         };
        		$scope.cleardata('pol_id');
        		$scope.cleardata('pod_id');
        		$scope.cleardata('poliso_id');
        		$scope.cleardata('podiso_id');
		     TransQuotService.setObject($scope.transQuot);
		        $scope.getTranslationList();

		    }
		 $scope.verifyList=[];
		  $scope.getTermsOfShipment = function() {

		        var data = {};
		        data["id"] = "FIFO";
		        data["text"] = "FI/FO";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "CY/FO";
		        data["text"] = "CY/FO";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "FI/CY";
		        data["text"] = "FI/CY";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "FI/HK";
		        data["text"] = "FI/HK";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "HK/FO";
		        data["text"] = "HK/FO";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "HK/CY";
		        data["text"] = "HK/CY";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "CY/HK";
		        data["text"] = "CY/HK";
		        $scope.termsofshipmentList.push(data);
		        
		        data = {};
		        data["id"] = "CY/CY";
		        data["text"] = "CY/CY";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "FI/TK";
		        data["text"] = "FI/TK";
		        $scope.termsofshipmentList.push(data);
		        data = {};
		        data["id"] = "TK/FO";
		        data["text"] = "TK/FO";
		        $scope.termsofshipmentList.push(data);
		        
		        data = {};
		        data["id"] = "TK/CY";
		        data["text"] = "TK/CY";
		        $scope.termsofshipmentList.push(data);
		        
		        data = {};
		        data["id"] = "Y";
		        data["text"] = "YES";
		        $scope.verifyList.push(data);
		        data = {};
		        data["id"] = "N";
		        data["text"] = "NO";
		        $scope.verifyList.push(data);
		    }
		  $scope.getTermsOfShipment();
		$scope.clearData=function(obj,name){ 
		 $scope.transQuot[name]='';
	     $('#'+obj).find('input').focus();
	    }
		 $('#validFromDate').datetimepicker({
		        format : 'DD/MM/YYYY',
		        pickTime: false
		    })
		    $('#validToDate').datetimepicker({
		        format : 'DD/MM/YYYY',
		        pickTime: false
		    })
		      $('#validCreatedDate').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            })
		    
		/*     $('#validFrom').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            })
            $('#validTo').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            })*/

		$scope.getTranslationListUtil = function(limit, offset) {
			var url = 'app/TransQuot/list?limit=' + limit + '&offset=' + offset;
			$http.get(url).success(function(data) {
				if (data.success == true) {
					$scope.pushTranslationListUtil(data);
					$scope.dataLoopCount++;
				} else {
					if ($scope.dataLoopCount == 0) {
						$scope.showEmptyLabel = true;
					}
					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
			
		};

	    $scope.verifiedRow =function(){
	        logger.logError('T/S Quotation already verified');
	    }
	    
	    $scope.verifyRow = function(flag,quotationNo,objTranslationItem) {
	        $scope.quotationNo = quotationNo;
	        ngDialog.openConfirm({
	            template :

	            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to verify the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

	            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
	            plain : true,
	            scope : $scope
	        }).then(function(value) { 
	            $http.post('app/Quotation/verifyflag?quotationNo='+quotationNo+'&flag='+flag).success(function(data) {
	                objTranslationItem.verifyflag=flag
	          logger.logSuccess("flag Updated Successfully");

	        }).error(function(data) {
	            logger.logError("Error Please Try Again");
	        });
	        });
	 
	         
	        
	    };
		 $scope.sendMail = function(QuotationNo) {
		        $http.post('app/TransQuotSel/sendMail', QuotationNo).success(function(datas) {
		            if (datas.success == true) {
		                logger.logSuccess("Mail sent Successfully");
		            } else {
		                logger.logError("Unable to sent mail");
		            }
		        }).error(function(data) {
		            logger.logError("Unable to sent mail");
		        });

		    }
		 
		$scope.pushTranslationListUtil = function(data) {
			if (utilsService.isUndefinedOrNull(data.lTransQuotBean)) {

				$scope.showEmptyLabel = true;

			} else {

				$scope.rowCollection = $scope.rowCollection.concat(data.lTransQuotBean);

			}
		};
		
		  $scope.bulkModification = function(quotationNo) {
		        $location.path("/transhQuotList/bulkmodify");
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
	
		$scope.search = function(transQuot) {
			console.log(transQuot);
			$scope.searchObject = {
				quotationNo : '',
				mloshtname : '',
				validFrom : '',
				pod : '',
				pol : '',
				mlo : '',
				validTo : '',
				podiso : '',
                poliso : '',
			termsofshipment:'',
			isactive:true,
			   verifyflag:'',
	            prmoc:false,
	            validCreated : '',
	            custCategory:''
	            
			};
			transQuot.validFrom = $('#validFrom').val();
			transQuot.validTo = $('#validTo').val();
			transQuot.validCreated = $('#validCreated').val();

			$scope.rowCollection = [];
			if (transQuot.mloshtname != '' && transQuot.mloshtname != null)
				$scope.searchObject.mloshtname = transQuot.mloshtname;

			if (transQuot.quotationNo != '' && transQuot.quotationNo != null)
				$scope.searchObject.quotationNo = transQuot.quotationNo;
			
			if (transQuot.custCategory != '' && transQuot.custCategory != null)
                $scope.searchObject.custCategory = transQuot.custCategory;
			
			  if($("#quotationNo .selectivity-single-select-input").val() ==''){
	                $scope.searchObject.quotationNo = '';
	            }else   if (quotation.quotationNo != '' && quotation.quotationNo != null){
	                $scope.searchObject.quotationNo = transQuot.quotationNo;
	            }
	                
			  

			/*if (transQuot.pod != '' && transQuot.pod != null)
				$scope.searchObject.pod = transQuot.pod;

			if (transQuot.pol != '' && transQuot.pol != null)
				$scope.searchObject.pol = transQuot.pol;*/

			if (transQuot.validTo != '' && transQuot.validTo != null)
				$scope.searchObject.validTo = $filter('date')(transQuot.validTo, 'dd-MM-yyyy');

			if (transQuot.validFrom != '' && transQuot.validFrom != null)
				$scope.searchObject.validFrom = $filter('date')(transQuot.validFrom, 'dd-MM-yyyy');
			
			if (transQuot.validCreated != '' && transQuot.validCreated != null)
                $scope.searchObject.validCreated = $filter('date')(transQuot.validCreated, 'dd-MM-yyyy');
			
			/*if (transQuot.podiso != '' && transQuot.podiso != null)
                $scope.searchObject.podiso = transQuot.podiso;

            if (transQuot.poliso != '' && transQuot.poliso != null)
                $scope.searchObject.poliso = transQuot.poliso;*/
            
          
            if (transQuot.verifyflag != '' && transQuot.verifyflag != null)
                $scope.searchObject.verifyflag = transQuot.verifyflag;
            
            if (transQuot.prmoc != '' && transQuot.prmoc != null)
                $scope.searchObject.prmoc = transQuot.prmoc;
            
			$scope.searchObject.termsofshipment = transQuot.termsofshipment;
			$scope.searchObject.isactive = transQuot.isactive; 
        	$scope.searchObject.pol =$scope.checkundefined($scope.transQuot.pol)?'':$scope.transQuot.pol.join("','");
        	$scope.searchObject.pod =$scope.checkundefined($scope.transQuot.pod)?'':$scope.transQuot.pod.join("','");
        	$scope.searchObject.poliso =$scope.checkundefined($scope.transQuot.poliso)?'':$scope.transQuot.poliso.join("','");
        	$scope.searchObject.podiso =$scope.checkundefined($scope.transQuot.podiso)?'':$scope.transQuot.podiso.join("','");
			TransQuotService.setObject($scope.transQuot);
			console.log($scope.searchObject);
			$http.post('app/TransQuot/searchTransQuot', $scope.searchObject).success(function(data) {
				if (data.success == true) {
					$scope.pushTranslationListUtil(data);
				} else {

					$scope.showEmptyLabel = true;

					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}
		
		$scope.excelexport = function(transQuot) {
            console.log(transQuot);
            $scope.searchObject = {
                quotationNo : '',
                mloshtname : '',
                validFrom : '',
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                podiso : '',
                poliso : '',
            termsofshipment:'',
            isactive:true,
            type : 'QT',
            verifyflag:'',
            prmoc:false,
            custCategory:''
            };
          
            
            transQuot.validFrom = $('#validFrom').val();
            transQuot.validTo = $('#validTo').val();

            
            if (transQuot.mloshtname != '' && transQuot.mloshtname != null)
                $scope.searchObject.mloshtname = transQuot.mloshtname;

            if (transQuot.quotationNo != '' && transQuot.quotationNo != null)
                $scope.searchObject.quotationNo = transQuot.quotationNo;
            
            if (transQuot.custCategory != '' && transQuot.custCategory != null)
                $scope.searchObject.custCategory = transQuot.custCategory;
            
              if($("#quotationNo .selectivity-single-select-input").val() ==''){
                    $scope.searchObject.quotationNo = '';
                }else   if (quotation.quotationNo != '' && quotation.quotationNo != null){
                    $scope.searchObject.quotationNo = transQuot.quotationNo;
                }
                    
              

            /*if (transQuot.pod != '' && transQuot.pod != null)
                $scope.searchObject.pod = transQuot.pod;

            if (transQuot.pol != '' && transQuot.pol != null)
                $scope.searchObject.pol = transQuot.pol;*/

            if (transQuot.validTo != '' && transQuot.validTo != null)
                $scope.searchObject.validTo = $filter('date')(transQuot.validTo, 'dd-MM-yyyy');

            if (transQuot.validFrom != '' && transQuot.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(transQuot.validFrom, 'dd-MM-yyyy');
            
            /*if (transQuot.podiso != '' && transQuot.podiso != null)
                $scope.searchObject.podiso = transQuot.podiso;

            if (transQuot.poliso != '' && transQuot.poliso != null)
                $scope.searchObject.poliso = transQuot.poliso;*/
            
            if (transQuot.verifyflag != '' && transQuot.verifyflag != null)
                $scope.searchObject.verifyflag = transQuot.verifyflag;
            
            if (transQuot.prmoc != '' && transQuot.prmoc != null)
                $scope.searchObject.prmoc = transQuot.prmoc;
            
            $scope.searchObject.termsofshipment = transQuot.termsofshipment;
            $scope.searchObject.isactive = transQuot.isactive; 
            TransQuotService.setObject($scope.transQuot);
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            
           
            
      $scope.filename="TSQuotation"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
      $scope.searchObject.filename="TSQuotation"+day+""+mon+""+yr+""+n+""+s+""+ms;
    
        	$scope.searchObject.pol =$scope.checkundefined($scope.transQuot.pol)?'':$scope.transQuot.pol.join("','");
        	$scope.searchObject.pod =$scope.checkundefined($scope.transQuot.pod)?'':$scope.transQuot.pod.join("','");
        	$scope.searchObject.poliso =$scope.checkundefined($scope.transQuot.poliso)?'':$scope.transQuot.poliso.join("','");
        	$scope.searchObject.podiso =$scope.checkundefined($scope.transQuot.podiso)?'':$scope.transQuot.podiso.join("','");
    
    $http.post('app/Quotation/excelexport', $scope.searchObject).success(function(data) {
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
        }

		$scope.getTranslationList = function() {
		    console.log('inside');
			$scope.showEmptyLabel = false;
			$scope.offsetCount = 0;
			$scope.limitCount = 1000;
			$scope.rowCollection = [];
			var start = new Date().getTime();
			var url = 'app/TransQuot/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
			$http.get(url).success(function(data) {
				if (data.success == true) {
				    
				     
		            //forloop...time to ms
		                  for(var i =0;i<data.lTransQuotBean.length;i++){
		                      var dateSplitted = data.lTransQuotBean[i].quotatondt.split("/").reverse().join("/");
		                      var  ms = Date.parse(dateSplitted);
		                      console.log(dateSplitted +" : " +ms)
		                      data.lTransQuotBean[i].quotatondt1=ms;
		                  }
		                  //forloop...time to ms
                          for(var i =0;i<data.lTransQuotBean.length;i++){
                              var dateSplitted = data.lTransQuotBean[i].validFrom.split("/").reverse().join("/");
                              var  ms = Date.parse(dateSplitted);
                              console.log(dateSplitted +" : " +ms)
                              data.lTransQuotBean[i].validFrom1=ms;
                          }
                    
                          //forloop...time to ms
                          for(var i =0;i<data.lTransQuotBean.length;i++){
                              var dateSplitted = data.lTransQuotBean[i].validTill.split("/").reverse().join("/");
                              var  ms = Date.parse(dateSplitted);
                              console.log(dateSplitted +" : " +ms)
                              data.lTransQuotBean[i].validTill1=ms;
                          }
                    
                    
				    
				    
				    
				    
					$scope.pushTranslationListUtil(data);
				} else {

					$scope.showEmptyLabel = true;

					logger.logError("Error Please Try Again");
				}
				var end = new Date().getTime();
				var time = end - start;
				console.log('Execution time: ' + time);
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

			console.log($scope.quotation);
		};
      
		
	

		/** ********Add,Edit and Delete******** */

		$scope.deleteRow = function(quotationNo,qppId, index) {

	        ngDialog.openConfirm().then(function() {
                var myURL = 'app/TransQuotSel/deleteQuotation?quotationNo='+quotationNo+'&qppid='+qppId;
                $http({
                    url : myURL,
                    data : quotationNo,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (data == true) {
                        var tableData = $scope.rowCollection;
                       // $scope.rowCollection.splice(index, 1);
                       // $scope.resetData();
                         angular.forEach( $scope.rowCollection, function(row, idx) {
                            if(row.quotationNo==quotationNo && row.qpp_id==qppId){
                                $scope.rowCollection.splice(idx, 1);
                            }
                          
                        }); 
                        logger.logSuccess("T/S Quotation Deleted Successfully");
                    } else {
                        logger.logSuccess("Error in Delete Quotation!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Quotation!");
                });
            }, function(reason) {
	            console.log('Modal promise rejected. Reason: ', reason);
	        });

		
		};

	

		$scope.addMode = false;
		$scope.addData = function() {
			$location.path("/transhQuotList/add");
		};
		$scope.addDataIso = function() {
            $location.path("/transhQuotList/addiso");
        };
		
		  $scope.view=function(quotationNo){           
		      
	         
	            $location.path("/transhQuotList/view/"+quotationNo);
	        }

		$scope.editRowBtn=function(quotationNo){
		  
		    $location.path("/transhQuotList/edit/"+quotationNo);
		}
		$scope.copyRow=function(quotationNo){
		   
            
            $location.path("/transhQuotList/copy/"+quotationNo);
        }
        
	// ------------ Added ------------
	$scope.copyAsCustRateRequest = function(quotationNo) {
		$location.path("/tscustRateRequest/copy/" + quotationNo);
	}
   // --------------------------------
		
		  
		    
		    
		 $rootScope.$on('$stateChangeStart', 
		            function(event, toState, toParams, fromState, fromParams){ 
		      
		                if(toState.url.indexOf("transhQuotList")!=-1 || fromState.url.indexOf("transhQuotList")!=-1){
		                    if(angular.isDefined($('#validFrom').val())){
		                        $scope.transQuot.validFrom = $('#validFrom').val();
		                    }
		                    if(angular.isDefined($('#validTo').val())){
		                        $scope.transQuot.validTo = $('#validTo').val();
		                    }
		                    
		                }else{
		                    $scope.transQuot = {
		                            quotationNo : '',
		                            mloshtname : '',
		                            validFrom : '',
		                            pod : '',
		                            pol : '',
		                            mlo : '',
		                            validTo : '',
		                            termsofshipment:'',
		                            isactive:true,
		                            podiso : '',
                                    poliso : '',
                                    verifyflag:'',
                                    prmoc:false
                                    
		                        };
		                    TransQuotService.setObject($scope.transQuot);
		                }
		            })
		            $scope.getData = function(){
		        
		     
	            var obj=TransQuotService.getObject();
	          
	            if((angular.isDefined(obj.quotationNo) && obj.quotationNo!='') || (angular.isDefined(obj.mloshtname) && obj.mloshtname!='')
	                    ||  (angular.isDefined(obj.validFrom) && obj.validFrom!='') ||
	                    (angular.isDefined(obj.pol) && obj.pol!='')   || 
	                    (angular.isDefined(obj.pod) && obj.pod!='')   || 
	                    (angular.isDefined(obj.validTo) && obj.validTo!='') ||
	                    (angular.isDefined(obj.termsofshipment) && obj.termsofshipment!='')  
	                    ||  (angular.isDefined(obj.poliso) && obj.poliso!='') ||
	                    (angular.isDefined(obj.poliso) && obj.poliso!='')){
	                
	                $scope.setData(obj);
	                $scope.search($scope.transQuot);
	            }else{
	                $scope.getTranslationList();
	                TransQuotService.setObject($scope.transQuot);
	            }
	         
	        };
	       
	        $scope.setData=function(obj){
	            if(angular.isDefined(obj)){
	               $('#validFrom').val(obj.validFrom);
	               $('#validTo').val(obj.validTo);
	            $scope.transQuot.validFrom = obj.validFrom;
	            $scope.transQuot.validTo = obj.validTo;
	            $scope.transQuot.mloshtname = obj.mloshtname;
	            $scope.transQuot.pol = obj.pol;
	            $scope.transQuot.pod = obj.pod;
	            $scope.transQuot.termsofshipment = obj.termsofshipment;
	            $scope.transQuot.isactive = obj.isactive;	           
	            $scope.transQuot.quotationNo = obj.quotationNo;
	            $("#quotationNo .selectivity-single-select-input").val(obj.quotationNo);
	            $scope.transQuot.isactive = obj.isactive;
	            $scope.transQuot.poliso = obj.poliso;
                $scope.transQuot.podiso = obj.podiso;
                $scope.transQuot.verifyflag = obj.verifyflag;
                $scope.transQuot.prmoc = obj.prmoc;
               
	            }
	        }
	        $scope.getData();
		    $scope.getDropdownvalue = function() {
		        
		        $scope.custCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
		            {id:'CAT_C',text:'CAT C'}];
		        
		        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
		            $scope.portiso = datas;
		        }).error(function(data) {

		        });
                $http.get('app/TransQuot/getQuotation').success(function(datas) {
                    $scope.quotation = datas;
                    $http.get('app/TransQuotSel/getPort').success(function(datas) {
                        $scope.port = datas;
                $scope.cleardata('pol_id');
                $scope.cleardata('pod_id');
                $scope.cleardata('poliso_id');
                $scope.cleardata('podiso_id');
                var templist=[];
                $http.get('app/Quotation/getMloMaster').success(function(datas) {
                    $scope.mloList = datas.lQuotationBean;
                    
                   
                }).error(function(data) {

                });

             
                }).error(function(data) {

                });
                
                }).error(function(data) {

                });
                $http.post('app/dashboard/getUserObj').success(function(comdatas){
                    $scope.companyCode=comdatas.companyCode;
                }).error(function(datas){
                    logger.logError("Error");
                });
            }

        
        $scope.getDropdownvalue();
	

	});

app.controller('popupctrcheckctrl', function($stateParams, $timeout, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
	$scope.popupctrcheck = function() {
		
		$http.post('app/TransQuot/popupcontrolctrl', $scope.transQuot).success(function(result) {
			if (result.success) {
				logger.logSuccess(result.message);
				if ($scope.transQuot.holdRls == 'H') {
					$scope.rowCollection[$scope.index].holdrelease = true;
					ngDialog.close();
				} else if ($scope.transQuot.holdRls == 'R') {
					$scope.rowCollection[$scope.index].holdrelease = false;
					ngDialog.close();
				}
				ngDialog.close();
			} else {
				logger.logError("Unable to Save");
				ngDialog.close();
			}

		}).error(function(result) {
			logger.logError("Unable to Save");
			ngDialog.close();
		})

	}

});
