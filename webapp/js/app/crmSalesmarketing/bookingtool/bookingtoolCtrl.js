/*'use strict';*/
app .controller(
				'bookingToolCtrl',
				function($scope, $timeout, $stateParams, $filter, $rootScope,
						$http, $location, logger, utilsService, $state,
						sharedProperties, $window, ngDialog, $interval,$timeout,
						validationService, toaster, $controller, $injector) {

					$scope.isEdit = false;
					$scope.bookViaQt = false;
					 var today = new Date();
					    var dd = today.getDate();
					    var mm = today.getMonth()+1;

					    var yyyy = today.getFullYear();
					    if(dd<10){
					        dd='0'+dd
					    } 
					    if(mm<10){
					        mm='0'+mm
					    } 
					    var today = dd+'/'+mm+'/'+yyyy;
					    
					$scope.bookingData = {
							bookingId : '',
							bookingNo : '',
							bookingDate : today,
							origin : '',
							vessel : '',
							voyage : '',
							pol : '',
							customer : '',
							customerName : '',
							pod : '',
							quotation : '',
							destination : '',
							service : 'COC',
							payer : '',
							line : '',
							agent : '',
							quotationDate : '',
							agentParty : '',
							leg:'1',
							pod1:'',
							pod2:'',
							shipper : '',
							consignee : '',
							fforwarder : '',
							notifyParty : '',
							facParty : '',
							irbParty : '',
							cha : '',
							stuffing : '',
							rLicd : '',
							rPol : '',
							rPod : '',
							rDicd : '',
							rSwitchAgent : '',
							rSwitchPort : '',
							carriageBy : '',
							freeDays : 0,
							croStatus:'',
							remarks : '',
							otCharge : '',
							freight : '',
							value:'',
							check:'',
							soc : false,
							frightTerms:'',
							bookingType:'1',
							othercharges:'',
							stuffingLocation:'',
							agentbrn:'',
							shipperCode:'',
							shipperNamee:'',
							cfAgentCode:'',	
							cfAgentName:'',
							haulierCode:'',
							haulierName:'',
							rotationNo:'',
							linecode:'',
							fportdDischarge:'',
							fportName:'',
							sportDischarge:'',
							sportName:'',
							finalDesti:'',
							finalPort:'',
							deliveyTerminal:'',
							exportReceive:'',
							expiryDate:'',
							mtyavailable:'',
						    orgin:'',
							cnNo :'',
							etdsailDate:'',
							cutoffDate:'',
							etasailDate:'',
							exchangeRate:'',
							currency:'',
							connectvoyage:'',
							connectvessel:'',
							isemptyRepo:'',
							emptyRepo:'',
							depot :'',
							crovalidDate:'',
							hsCode:'',
							
							vesselMerge:'',
							voyageMerge:'',
							customerMerge:'',
							polMerge:'',
							fpodMerge:'',
							sourceBookingMerge:'',
							destinationBookingMerge:'',
							
							boxData : [],
							addchargeData : [],
							routingData : [],
							containerDtlList:[],
							sourceBookContainerList:[]
							 
						
					};
					
					
					
					 
					 
					
					$scope.addBxRow = function(){
						var tempBoxData = {
								bookingDtlId : '',
								cntrType : '',
								noOfBox : '',
								commodity : '',
						}
						$scope.bookingData.boxData.push( tempBoxData);
					}
					
					$scope.addBxRow();
					
					$scope.addRtRow = function(){
						var tempRtData = {
								bookingRoutingId : '',
								fromPort : '',
								toPort : '',
								throughSlot : '',
								vessel : '',
								voyage : '',
								eta : '',
								etd : '',
								status : '',
								rVesselList : $scope.vesselList,
								rVoyageList : []
						}
						$scope.bookingData.routingData.push( tempRtData);
					}

					$scope.addCredRowCD = function(){
						var tempCntrData = {
								bookingCntrId : '',
								cntrType : '',
								cntrNo : '',
								sealNo : '',
								dropOffMode : '',
								isDG : false,
								isReefer : false,
								isFlexi : false,
								isOOG : false
						}
						$scope.bookingData.cntrData.push( tempCntrData);
					}
					
					
					$scope.addcntrList = function(){
						var cntrdtlList = {
								select:false,
								cntrNo : '',
								type : '',
								jobNo : '',
								bookingNo : '',
								containerNumber : '',
								gateOutNo :'',
								gateOutDtlid:'',
								croNo:''
								
						}
						$scope.bookingData.containerDtlList.push( cntrdtlList);
					}
					

					$scope.sourceCntrList = function(){
						var srcntrdtlList = {
								select:false,
								cntrNo : '',
								type : '',
								jobNo : '',
								bookingNo : '',
								containerNumber : '',
								gateOutNo :'',
								gateOutDtlid:'',
 								
						}
						$scope.bookingData.sourceBookContainerList.push( srcntrdtlList);
					}
					
					
					/* $('#bookingNo1').selectivity({
					       ajax : {
					           url : $stateParams.tenantid+'/app/bookingtool/getBookingCode',
					           dataType : 'json',
					           minimumInputLength : 4,
					           quietMillis : 250,
					           params : function(term, offset) {
					               return {
					            	   bookingNo : term,
					                   page : 1 + Math.floor(offset / 30)
					               };
					           },
					           processItem : function(item) {
					               return {
					                   id : item.id,
					                   text : item.text
					               };
					           },
					           results : function(data, offset) {
		 			               return {
					                 
					                   results : data.bookingNumList,
					                   more : (offset + data.bookingNumList.length > data.total_count)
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
					     
					   });*/
					
					/*$http.get($stateParams.tenantid+ '/app/bookingtool/getBookingNumberList').success(function(data) {
						if(data!=null && data.length>0){
							$scope.bookingNoList= data;
						}
					});*/
					


					$http.get($stateParams.tenantid+ '/app/commonUtility/getVesselList').success(function(data) {
						$scope.vesselList = data;
					});
					
					
					$scope.voyageList=[];
					 $scope.$watch('bookingData.vesselMerge', function(newValue, oldValue) {
					      if(newValue!=null && newValue!=undefined && newValue != ''){
					    	  $http.post($stateParams.tenantid+ '/app/commonUtility/getVoyageVessel',newValue).success(function(data) {
									$scope.voyageList = data;
					    	  });
					      }
					     
					    });
					 
					 $scope.polList = [];
					 $scope.$watch('bookingData.voyageMerge', function(newValue, oldValue) {
					      
				  		  
				  		  if($scope.bookingData.voyageMerge!=null && $scope.bookingData.voyageMerge!=undefined && $scope.bookingData.voyageMerge != ''){
						    	  $http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByVoyage',newValue).success(function(data) {
						    		  $scope.polList = data;
						    	  })

						      }
				   
				  });
					
					 $scope.rPodList = [];
					 $http.get($stateParams.tenantid+ '/app/commonUtility/getPortDepot').success(function(data) {
							$scope.rPodList = data.commonUtilityBean;
				
						});
				    
				    
					 $http.get($stateParams.tenantid+ '/app/commonUtility/getshipConsigneeList').success(function(data1) {
							$scope.mloList = data1;
						});
					
					 
					 $scope.sourceBookList =[];
					 $scope.$watchCollection('[bookingData.vesselMerge,bookingData.voyageMerge,bookingData.customerMerge,bookingData.polMerge,bookingData.fpodMerge]', function(newValue, oldValue) {
						 if($scope.bookingData.vesselMerge != null && $scope.bookingData.vesselMerge != '' && $scope.bookingData.vesselMerge != undefined 
							        && $scope.bookingData.voyageMerge != null && $scope.bookingData.voyageMerge != '' && $scope.bookingData.voyageMerge != undefined
							        && $scope.bookingData.customerMerge != null && $scope.bookingData.customerMerge != '' && $scope.bookingData.customerMerge != undefined
							        && $scope.bookingData.polMerge != null && $scope.bookingData.polMerge != '' && $scope.bookingData.polMerge != undefined
							        && $scope.bookingData.fpodMerge != null && $scope.bookingData.fpodMerge != '' && $scope.bookingData.fpodMerge != undefined){
							 
							 $http.post($stateParams.tenantid+ '/app/bookingtool/GetMergeBookingDetails?vesselMerge='+$scope.bookingData.vesselMerge+'&voyageMerge='+$scope.bookingData.voyageMerge+'&customerMerge='+$scope.bookingData.customerMerge+'&polMerge='+$scope.bookingData.polMerge+'&fpodMerge='+$scope.bookingData.fpodMerge).success(function(data) {
								 if(data.primaryBookingList.length > 0 ){
									 $scope.sourceBookList = data.primaryBookingList;
								 } else{
									 $scope.sourceBookList =[];
								 }
								 
								
					    	  });
						 
						 }
					 });
					 
					 
					 $scope.$watch('bookingData.sourceBookingMerge', function(newValue, oldValue) {
						 if($scope.bookingData.sourceBookingMerge != null && $scope.bookingData.sourceBookingMerge != '' && $scope.bookingData.sourceBookingMerge != undefined  ){
							 
							 $http.post($stateParams.tenantid+ '/app/bookingtool/GetSourceBookCntrDetails?sourceBookingMerge='+$scope.bookingData.sourceBookingMerge).success(function(data) {
								 if(data.sourceBookContainerList.length > 0 ){
									 $scope.bookingData.sourceBookContainerList = data.sourceBookContainerList;
								 } else{
									 logger.logError('Container Details is not available to Merge!');
									 $scope.bookingData.sourceBookContainerList =[];
								 }
								 
								
					    	  });
						 
						 }
					 });
					 
					 
					$scope.containerCount = true;
					$scope.searchBooking = function(bookingNumber) {
						if (bookingNumber != '' && bookingNumber != undefined && bookingNumber != null) {
							$http.post($stateParams.tenantid+ '/app/bookingtool/getvalues',bookingNumber).success(function(data) {
								if(data.success){
									$scope.bookingData = data.bookingBean;
									$scope.bookingData.containerDtlList = data.blContainerDatalist;
								
									if (data.blContainerDatalist.length == 0){
									$scope.containerCount = false;
								}else{
									$scope.containerCount = true;
								}
								}else{
									logger.logError(data.message);
									$scope.bookingData = [];
								}
								
							});
						} else {
							logger.logError('Please Select the Booking Number!');
						}
						$scope.searchSrc = true;
					};
					
					  $scope.temp = {
							  bookingData :{},
							  selectContainerDtl : [],
							  unSelectContainerDtl : [],

				         };
					  $scope.bookingData;
					  $scope.tempShow=false;
						 
					  $scope.save = function(bookingtool) {
						  
							$scope.temp.selectContainerDtl =[];
							$scope.temp.unSelectContainerDtl = [];
							
							if($scope.bookingData.containerDtlList.length > 1){
							 
							for(var i=$scope.bookingData.containerDtlList.length-1;i>=0;i--){
								if($scope.bookingData.containerDtlList[i].select ==false){
									$scope.temp.unSelectContainerDtl.push($scope.bookingData.containerDtlList[i]);
								}
							}
							
							for(var i=$scope.bookingData.containerDtlList.length-1;i>=0;i--){
								if($scope.bookingData.containerDtlList[i].select){
									$scope.temp.selectContainerDtl.push($scope.bookingData.containerDtlList[i]);
								}
							}
							
							if($scope.temp.selectContainerDtl.length > 0){
								 
							var rb = {
									bookingToolbean : $scope.bookingData,
									selectContainerDtl : $scope.temp.selectContainerDtl,
									unSelectContainerDtl : $scope.temp.unSelectContainerDtl
							}
							$scope.check = true;
						$http.post($stateParams.tenantid+'/app/bookingtool/insert',rb).success(function(result) {
							console.log("result" + result);
							if (result.success) {
								$scope.tempList=result.autoList;
								logger.logSuccess(result.message);
								$scope.bookingData ={};
								  $scope.selectContainerDtl = [];
								  $scope.unSelectContainerDtl = [];
								  $scope.bookingData.containerDtlList = [];
 								$scope.tempShow=true;
								//  $timeout( function(){
									//  $scope.tempShow=false;
							       // }, 6000 );
								$scope.noCnfrm();
									  
							} else {
								logger.logError(result.message);
								 $scope.check = false;
								 
										  $scope.bookingData ={};
										  $scope.selectContainerDtl = [];
										  $scope.unSelectContainerDtl = [];
										  $scope.bookingData.containerDtlList = [];

							         
							}
						
						
						}).error(function(result) {
							console.log("data" + result);
						});
						 	
						}else{
							logger.logError('Please Select the Container Number to Split...!');
						}
					  }else{
							logger.logError('More than 1 Container Number Should be Mandatory to Split the booking...!');
						}
					
					}
					  
					  $scope.tempsrceList = {
							  bookingData :{},
							  sourceSelectedContainerList : [],
							  sourceUnSelectedContainerList : [],
 
				         };
				 
 					  $scope.mergeBooking = function(bookingtool) { 
						  
 						 $scope.tempsrceList.sourceSelectedContainerList =[];
 						 $scope.tempsrceList.sourceUnSelectedContainerList =[];
 
 						for(var i=$scope.bookingData.sourceBookContainerList.length-1;i>=0;i--){
							if($scope.bookingData.sourceBookContainerList[i].select == false){
								$scope.tempsrceList.sourceUnSelectedContainerList.push($scope.bookingData.sourceBookContainerList[i]);
							}
						}
 						
							for(var i=$scope.bookingData.sourceBookContainerList.length-1;i>=0;i--){
								if($scope.bookingData.sourceBookContainerList[i].select){
									$scope.tempsrceList.sourceSelectedContainerList.push($scope.bookingData.sourceBookContainerList[i]);
								}
							}
							
							if($scope.tempsrceList.sourceSelectedContainerList.length > 0){
						 
							if($scope.bookingData.sourceBookingMerge != undefined &&  $scope.bookingData.sourceBookingMerge !=null && $scope.bookingData.sourceBookingMerge != "" ){
							 
								if($scope.bookingData.destinationBookingMerge != undefined &&  $scope.bookingData.destinationBookingMerge !=null && $scope.bookingData.destinationBookingMerge != "" ){

									if($scope.bookingData.destinationBookingMerge != $scope.bookingData.sourceBookingMerge ){
										
	
							var rb = {
									bookingToolbean : $scope.bookingData,
									sourceSelectedContainerList : $scope.tempsrceList.sourceSelectedContainerList,
									sourceUnSelectedContainerList : $scope.tempsrceList.sourceUnSelectedContainerList
  							}
							
						$http.post($stateParams.tenantid+'/app/bookingtool/saveMergeBooking',rb).success(function(result) {
							console.log("result" + result);
							if (result.success) {
 								logger.logSuccess(result.message);
								$scope.bookingData ={};
							} else {
								logger.logError(result.message);
								 $scope.bookingData ={};
							}
						}).error(function(result) {
							console.log("data" + result);
						});
						 
						}else{
							 logger.logError("Source and Destination Booking No. Should not be same.."+$scope.bookingData.sourceBookingMerge);
										
						 }
						}else{
							logger.logError('Please Select the Destination Booking No. to Merge...!');
						}
 					  }else{
							logger.logError('Please Select the Source Booking No. to Merge...!');
						}
 					  }else{
							logger.logError('Please Select the Container List...!');
						}
					}
					
					
					$scope.cancel = function() {
						$state.go('dashboard.list',{tenantid:$stateParams.tenantid});
					}

					
					 
				});
 


