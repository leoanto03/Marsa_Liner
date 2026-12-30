/*'use strict';*/
app.controller(
	'bookingAddCtrl',
	function($scope, $timeout, $stateParams, $filter, $rootScope,
		$http, $location, logger, utilsService, $state,
		sharedProperties, $window, ngDialog, $interval,
		validationService, toaster, $controller, $injector, ListService) {

		$scope.copy=false;
		$scope.showHRDetail = false;
		$scope.showinvcus = false;
		$scope.value = false;
		$scope.saveCount = 0;
		$scope.vesselList = [];
		$scope.voyageList = [];
		$scope.polList = [];
		$scope.podList = [];
		$scope.mloList = [];
		$scope.agentList = [];
		$scope.payerList = [];
		$scope.lineList = [];
		$scope.containerList = [];
		$scope.quotationList = [];
		$scope.destinationList = [];
		$scope.containerTypeList = [];
		$scope.agentPartyList = [];
		$scope.shipperList = [];
		$scope.consigneeList = [];
		$scope.fFrwdList = [];
		$scope.notifyPartyList = [];
		$scope.FACPartyList = [];
		$scope.irbPartyList = [];
		$scope.CHAList = [];
		$scope.stuffingList = [];
		$scope.licdList = $scope.mloList = [];
		$http.get($stateParams.tenantid + '/app/commonUtility/getCustomerName').success(function(data1) {
			$scope.containerTypeList = data1.containerTypeList;
		});[];
		$scope.rPolList = [];
		$scope.rPodList = [];
		$scope.dicdList = [];
		$scope.fromPortList = [];
		$scope.toPortList = [];
		$scope.rVesselList = [];
		$scope.rVoyageList = [];
		$scope.rSwitchPortList = [];
		$scope.rSwitchAgentList = [];
		$scope.statusList = [{
			id: 'Active',
			text: 'Active'
		}, {
			id: 'Inactive',
			text: 'Inactive'
		}];
		$scope.rThSlotList = [{
			id: 'Y',
			text: 'Y'
		}, {
			id: 'N',
			text: 'N'
		}];
		$scope.commodityList = [];
		$scope.freightList = [
			{ id: '1', text: 'Collect' },
			{ id: '2', text: 'Prepaid' },
			{ id: '3', text: 'Third Party Collect' },
			{ id: '4', text: 'Others' },
			{ id: '5', text: 'DTHC' },
			{ id: '6', text: 'Prepaid-CT' },
			 {id: '9', text: 'Collect-CT'},
			{ id: '7', text: 'Third Party Prepaid' },

		];


		$scope.otherChargeList = [
			{ id: '1', text: 'Collect' },
			{ id: '2', text: 'Prepaid' },
			{ id: '3', text: 'Third Party Collect' },
			{ id: '4', text: 'Others' },
			{ id: '5', text: 'DTHC' },
			{ id: '6', text: 'Prepaid-CT' },
			 {id: '9', text: 'Collect-CT'},
			{ id: '7', text: 'Third Party Prepaid' },

		];

		$scope.bookingTypeList = [
			{ id: '1', text: 'Direct' },
			{ id: '2', text: 'T/S-Thru-slot' },
			{ id: '3', text: 'T/S-SFS' },
			{ id: '4', text: 'Cross Trade T/S SFS' },
			{ id: '5', text: 'Nomination T/S SFS' },
			{ id: '6', text: 'Cross Trade Direct' },
			{ id: '7', text: 'Nomination Direct' },
 			{ id: '8', text: 'Cross Trade T/S Thru Slot' },
 			{ id: '9', text: 'Nomination T/S Thru Slot' },
 
		];

	 
		$scope.LegType = [
			{ id: '1', text: '1' },
			{ id: '2', text: '2' },
			{ id: '3', text: '3' },
			{ id: '4', text: '4' }
		];


		$scope.cargoTypeList = [
			{ id: '1', text: 'COCO' },
			{ id: '2', text: 'Coir' }
		];
		
		 $scope.haulageTypeList=[ 
		        {id: 'MERCHANT HAULAGE', text: 'MERCHANT HAULAGE'},
		        {id: 'LINE HAULAGE', text: 'LINE HAULAGE'},
		        {id: 'EITHER', text: 'EITHER'}
		      ];
		   
		$scope.showhub = false;
		$scope.isEdit = false;
		$scope.bookViaQt = false;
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

		$scope.bookingData = {
			bookingId: '',
			bookingNo: '',
			bookingDate: today,
			origin: '',
			vessel: '',
			voyage: '',
			pol: '',
			sauFlag: '',
			customer: '',
			invtocustomer: '',
			invtocustomerName: '',
			customerName: '',
			pod: '',
			quotation: '',
			destination: '',
			service: 'COC',
			payer: '',
			line: '',
			agent: '',
			quotationDate: '',
			agentParty: '',
			leg: '1',
			pod1: '',
			pod2: '',
			pod3: '',
			shipper: '',
			consignee: '',
			fforwarder: '',
			notifyParty: '',
			facParty: '',
			irbParty: '',
			cha: '',
			stuffing: '',
			rLicd: '',
			rPol: '',
			rPod: '',
			rDicd: '',
			rSwitchAgent: '',
			rSwitchPort: '',
			carriageBy: '',
			freeDays: 0,
			polfreeDays: 0,
			croStatus: '',
			remarks: '',
			otCharge: '',
			freight: '',
			value: '',
			check: '',
			soc: false,
			haulageType:'',

			boxData: [],
			addchargeData: [],
			routingData: [],
			quotationDtl: [],
			frightTerms: '',
			bookingType: '1',
			otherCharge: '',
			portNetNo: '',
			bookingType2: '',
			bookingType3: '',
			bookingType4: '',
			bookingType5 :'',
			stuffingLocation: '',
			agentbrn: '',
			shipperCode: '',
			shipperNamee: '',
			cfAgentCode: '',
			cfAgentName: '',
			haulierCode: '',
			haulierName: '',
			rotationNo: '',
			linecode: '',
			fportdDischarge: '',
			fportName: '',
			sportDischarge: '',
			sportName: '',
			finalDesti: '',
			finalPort: '',
			deliveyTerminal: '',
			exportReceive: '',
			expiryDate: '',
			mtyavailable: '',
			orgin: '',
			cnNo: '',
			etdsailDate: '',
			cutoffDate: '',
			etasailDate: '',
			exchangeRate: '',
			currency: '',
			connectvoyage: '',
			connectvessel: '',
			isemptyRepo: 'N',
			isRemarks: '',
			emptyRepo: '',
			depot: '',
			crovalidDate: '',
			crovalidDateFrom: '',
			hsCode: '',
			portgateinDate: '',
			vesselOperator: '',
			vesselService: '',
			slotServiceOptr:'',
			feederCode:'',
 			salesName:'',
			cyDate:'',
			returnDate:'',
			commodityValue:'',
			actualShipper:'',
			podform13:'',
			bookingSlotTill:''
		};


		///CONSIGNEEE *************************************************************

		$scope.consignee = {
			consigneecode: '',
			blNo: '',
			consigname: '',
			consigaddress: '',
			consigcountry: '',
			consigtel: '',
			consigemail: '',
			consigtaxnumber: '',
			consigcustname: '',
			created_by: '',
			created_date: '',
			modified_by: '',
			modified_date: '',

		};

		$scope.consigneeAdd = function() {

			ngDialog.open({
				template: '/views/ConsigneeAddPage.jsp',
				scope: $scope,
				showClose: false
			});
			
			
			$scope.getdropdown();

			$scope.consigneeUpdate ={
					sNo:'',
			  		consigname : '',
			 		consigcountry : '',
			 		consigtype :'CUSTOMER',
					consigpanno : '',
					consigCINno : '',
					consigICEno : '',
					iceWiseList : [],
					dpdWiseList : [],
			        consigtaxExempted:'false',
			   			isblock:false,
			   			nongst:false,
			   			deactivePanGst:false,
			   			mobileno:''
			 };
			
			
		};
		
		
		$rootScope.cancelPopup = function() {
			ngDialog.close();
		};


	  
	  $scope.addCredRow = function(index) { 
		    if($scope.consigneeUpdate.consigpanno ==null || $scope.consigneeUpdate.consigpanno =='' || $scope.consigneeUpdate.consigpanno==undefined)
		    {
		    	 var n =1;
				   angular.forEach( $scope.consigneeUpdate.iceWiseList, function(row, index) {
								 n= n+1;
							});
					for(var i=1;i<=9;i++){ 
						if(n == i){
							n = '0'+n;
						} 
					}
		    	
		    	var period = {
						id:'',
			    		srNo:+n, 
						address : '',
						state : '',
						stateGstCode:'',
					 	gstNo : '',
						tanNo : '',
						emailID :'',
				};
				$scope.consigneeUpdate.iceWiseList.push(period);
		 	   
		    }
		    else{
		    	 if($scope.consigneeUpdate.consigpanno !=null && $scope.consigneeUpdate.consigpanno !=''&& $scope.consigneeUpdate.consigpanno!=undefined){
		  		   

				       if($scope.consigneeUpdate.consigpanno.length!=10){
							
			   			 logger.logError("PAN NO should be 10 character");
			   				
			   			}
				       else if(!isNaN($scope.consigneeUpdate.consigpanno)){
							
				  			 logger.logError("PAN NO should be Alphanumeric");
				  				
				  	  }
				       else{
				      
			   if($scope.consigneeUpdate.iceWiseList.length > 0){
				   var n =1;
				   angular.forEach( $scope.consigneeUpdate.iceWiseList, function(row, index) {
								 n= n+1;
							});
					for(var i=1;i<=9;i++){ 
						if(n == i){
							n = '0'+n;
						} 
					}
				   var period1 = {
							id:'', 
				    		srNo:$scope.consigneeUpdate.consigpanno+'-'+n,
							address : '',
							state : '',
							stateGstCode:'',
						 	gstNo : '',
							tanNo : '',
							emailID :'',				};
					$scope.consigneeUpdate.iceWiseList.push(period1);
			   }else{
					var period = {
							id:'',
				    		srNo:$scope.consigneeUpdate.consigpanno+'-01', 
							address : '',
							state : '',
							stateGstCode:'',
						 	gstNo : '',
							tanNo : '',
							emailID :'',
					};
					$scope.consigneeUpdate.iceWiseList.push(period);
			   }   
			   }
			   }
			   else{
				   
					if($scope.consigneeUpdate.consigpanno==undefined){
						  logger.logError("PAN NO should be Alphanumeric");
						}
					else{
							
					      logger.logError("PAN NO should not be Empty");
							
						}
				   
			   }
		    }
		   
		  
	}


	$scope.removeCredRow =function(){
		//ngDialog.openConfirm().then(function() {
			var tmpDelList = [];
			for(var i=$scope.consigneeUpdate.iceWiseList.length-1;i>=0;i--){
				if($scope.consigneeUpdate.iceWiseList[i].select==true){
					tmpDelList.push($scope.consigneeUpdate.iceWiseList[i]);
					$scope.consigneeUpdate.iceWiseList.splice(i, 1);
				}
			}
		//})
	}

	$scope.addCredRow1 = function(index) {
		 //	         if($scope.consigneeUpdate.dpdWiseList.length == 0){
			  					var period1 = {
			  							id:'', 
						         		pod:'',
						     			terminal : '',
						     			customCode:'',
						     			terminalCode : '',
						     			cfsName : '',
						                cfsCustomsCode: '',
						     			cfsTerminalCode: '',
						     			cfsPanNo: '',
						     			cfsBondNo: '', 
								}; 
							
						$scope.consigneeUpdate.dpdWiseList.push(period1);  
			}

	
	
	//New addd consignee change

	var checkRowLen = [];
	$scope.periodRemove = function(period) {
		$scope.periodRow = [];
		angular.forEach(
				$scope.wareHouse.containerList,
				function(row, index) {
					checkRowLen = [];
					var check = row.select;
					if (check == undefined
							|| check == "") {
						$scope.periodRow.push(row);
					} else {
						checkRowLen.push(index);
					}
				});

		$scope.wareHouse.containerList = $scope.periodRow;

		if (checkRowLen.length == 0) {

			logger.logError("Please Select atleast one row");

		} else {
			checkRowLen = [];
		}

		if ($scope.wareHouse.containerList.length > 0) {
			angular.forEach(  $scope.wareHouse.containerList,
					function(row, index) {
						row.seq = index + 1
					})

		}

	}

	//



	$scope.removeCredRow1 =function(){
		//ngDialog.openConfirm().then(function() {
			var tmpDelList = [];
			for(var i=$scope.consigneeUpdate.dpdWiseList.length-1;i>=0;i--){
				if($scope.consigneeUpdate.dpdWiseList[i].select==true){
					tmpDelList.push($scope.consigneeUpdate.dpdWiseList[i]);
					$scope.consigneeUpdate.dpdWiseList.splice(i, 1);
				}
			}
		//})
	}

	
	$scope.$watch('consigneeUpdate.consigcountry', function(newValue, oldValue) {
	    if(newValue!=null && newValue!=undefined && newValue != ''){
	  	
	  		  $http.post($stateParams.tenantid+'/api/consignee/getPortCountry?country='+newValue).success(function(result) {
		    	    	//console.log("Consignee  ",result); 
		    	    	  $scope.portList1=result;
		    	        	    	
		    	    })
		    	    
		    	    if(newValue =='IN'){
			    		 $scope.isINCountry = true;
	  	        }
	  	
		    	    else{
	  		    $scope.isINCountry = false;
	  	        } 
	    
	    }else{
	  	
	    }
	});
	  
	  
	$scope.typeList=[
	    
	    { id: 'CUSTOMER', text: 'CUSTOMER' },
	    { id: 'FORWARDER', text: 'FORWARDER' },
	    { id: 'CUSTOMS BROKER(CHA)', text: 'CUSTOMS BROKER(CHA)' },
	    { id: 'TRANSPORTER', text: 'TRANSPORTER' },
	         
	]
	
	  $scope.getdropdown = function() {		  
			
			//state code
			 $http.post($stateParams.tenantid+'/api/consignee/getstateList').success(function(result) {
			    	$scope.stateList = result.stateList;
			    	$scope.cfsList = result.cfsList;
			        	    	
			    })
		}
	   

		$http.post($stateParams.tenantid + '/app/commonUtility/getCountryListPortmaster').success(function(data) {
 			$scope.countryList = data;

		});



		 
		
		// invoice to customer
		
		  if($scope.empId =='SFS0001' || $scope.empId =='SFS0002' || $scope.empId =='SFS0067' || $scope.empId =='SFS0008' ) {
 			  $scope.showinvcus = true;
		  }

		//hub booking
		$scope.$watch('bookingData.quotation', function(newValue, oldValue){
			if (newValue!= '' && newValue!= null && newValue != undefined){
				$http.post($stateParams.tenantid + '/app/booking/checkHubBooking?quotationNo='+ newValue).success(function(result) {
					if (result.rrcount > 0){
					    $scope.showhub = true;
						$scope.bookingData.isHubBooking = true;
					}else {
						$scope.showhub = false;
					}
				});
			}
		});
		
		
		

		 // New Consignee Change
			
			$scope.SaveConAdd = function(consigneeForm, consignee) {

				const substring1 = "to order";
				const substring2 = "to the order";
				
			if(consignee.consigname.toLowerCase().indexOf(substring1) == -1 && consignee.consigname.toLowerCase().indexOf(substring2) == -1){
				
					
			 	if (consignee.consigname ==null || consignee.consigname ==''|| consignee.consigname==undefined) {
					 logger.logError("Consignee Name should not be Empty");
				}else if($scope.isINCountry){

					if ((consignee.consigpanno ==null || consignee.consigpanno==''|| consignee.consigpanno==undefined) ) {
						
						if(consignee.consigpanno==undefined){
						  logger.logError("PAN NO should be Alphanumeric");
						}else{
							
					      logger.logError("PAN NO should not be Empty");
							
						}
					}

					 else if(consignee.consigpanno.length!=10){
							
			   			 logger.logError("PAN NO should be 10 character");
			   				
			   			}
					   else if(!isNaN(consignee.consigpanno)){
						
			  			 logger.logError("PAN NO should be Alphanumeric");
			  				
			  			}
					
					//
					
					else if(consignee.consigCINno!='' && consignee.consigCINno!=null && consignee.consigCINno==undefined){
				  			 logger.logError("CIN NO should be Alphanumeric");
					
					}

			       else if(consignee.consigCINno!='' && consignee.consigCINno!=null && consignee.consigCINno.length!=10){
				    logger.logError("CIN NO should be 10 character");
				 
				   }

			      else if(consignee.consigICEno!='' && consignee.consigICEno!=null && consignee.consigICEno==undefined){
					  
				    logger.logError("IEC should be Alphanumeric");
				
					}
			     else if(consignee.consigICEno!='' && consignee.consigICEno!=null && consignee.consigICEno.length!=10){
			       logger.logError("IEC should be 10 character");

			     }
			 			else if(consignee.consigtype ==null || consignee.consigtype ==''|| consignee.consigtype==undefined){
							
						 logger.logError("Type should not be Empty");
							
				}
			   			
					else{
						
					var periodRow;var periodRow1;var flag = true;var gstCheck = true;
					$scope.i=1;
					if($scope.consigneeUpdate.iceWiseList.length > 0){
					angular.forEach(consignee.iceWiseList, function(row, index) {	
					
								if ((row.state == undefined || row.state == "")) {
									 periodRow =true;
								}else if((row.stateGstCode == undefined || row.stateGstCode == "")){
									periodRow =true;
								}else if((row.gstNo == undefined || row.gstNo == "")){
									periodRow =true;
									
									if(row.gstNo == undefined){
									 logger.logError("Row No. "+$scope.i+" GST NO should be Alphanumeric");
									 gstCheck=false;
									 
									 }
		 						} 
								else if(row.gstNo.length!=15){
								
									 logger.logError("Row No. "+$scope.i+" GST NO should be 15 character");
									 gstCheck=false;
									 
									
								} 
								else if((row.emailID == undefined || row.emailID == "")){
									 logger.logError("Row No. "+$scope.i+" Email ID should not be empty");
									 gstCheck=false;
								}

								else if((row.contact == undefined || row.contact == "")){
									 logger.logError("Row No. "+$scope.i+" Contact No should not be empty");
									 gstCheck=false;
								}
								else{
									periodRow =false;
								} 
								
								if (row.emailID != undefined && row.emailID != null && row.emailID != '') {
			 			            var mail = row.emailID.trim().split(",");
			 			            var trimemail='';
						            for(var i in mail){
						                if(mail[i].trim() != '' && mail[i].trim() != null){
								            flag = $scope.validateEmail(mail[i].trim());
								            if(trimemail ==''){
								            	trimemail =mail[i].trim() ;
								            }else{
								            	row.emailID =trimemail = trimemail + ','+mail[i].trim();
								            }
						                }
			 			            }
						            
						        }
								
								$scope.i++;
								
							}); 
					
					}else{
						 logger.logError("IEC Wise Address BOX Details Should be Mandatory");
						 periodRow =true;
					}
					
					  if (flag != true){
							 logger.logError("Please Enter a valid emails in the IEC Wise Address box");

					  }else if(!gstCheck){
						  
						  
					  }
					  else{		  
					if(periodRow){
						 logger.logError("Mandatory fields should not be Empty in the IEC Wise Address box");
					}else{			
						angular.forEach(consignee.dpdWiseList, function(row, index) {
								if (row.pod == undefined || row.pod == "") {
								 periodRow1 =true;
							}  else{
								periodRow1 =false;
							}
						});
						
						if(periodRow1){
			   			 logger.logError("POD fields should not be Empty in the CFS BOX");
			   			 
			   		}else{   			
				   	  $http.post($stateParams.tenantid+'/api/consignee/updateConsigneeSave', consignee).success(function(result) {    	
				            if (result.success) {
				               		logger.logSuccess("Saved Successfully!"); 	
				                 	 ngDialog.close();
				                 	   $scope.getConsigneeNameList();

					            } else {
					            	logger.logError(result.message);
					            }             
				        });       
					 }
				    }
				   }
				}

					
				}
				else{
					
					
					if(consignee.consigcountry=='ID' && (consignee.consigtel ==null || consignee.consigtel=='')
							&& (consignee.consigemail ==null || consignee.consigemail=='') )
					{

						if(consignee.consigtel == undefined){
						 logger.logError("Consignee Telephone should be mandatory!");
						 
						 }else{
						 logger.logError("Consignee Email Address should be mandatory!");
						 }
					}
					
			        if(consignee.consigcountry ==null || consignee.consigcountry ==''|| consignee.consigcountry==undefined){
							
							 logger.logError("country should not be Empty");
				 				
				 			}
					 else if(consignee.address ==null || consignee.address ==''|| consignee.address==undefined){
							
						 logger.logError("Address should not be Empty");
			 				
			 			}
				 
					 else if(consignee.consigtel ==null || consignee.consigtel ==''|| consignee.consigtel==undefined){
							
						 logger.logError("Telephone No. should not be Empty");
			 				
			 			}
					 
					else{  	  $http.post($stateParams.tenantid+'/api/consignee/updateConsigneeSave', consignee).success(function(result) {    	
				            if (result.success) {
				               		logger.logSuccess("Saved Successfully!"); 	
				                 	 ngDialog.close();
				                 	   $scope.getConsigneeNameList();

					            } else {
					            	logger.logError(result.message);
					            }             
				        });  }
			}
			 	
		}else{
				
				logger.logError(" In this screen fill in Actual Consignee Details for POD Invoicing Purposes");
		}
			
		}; 


		//save
		$scope.saveConsignee = function(consignee, consigneeForm) {
			$http.post($stateParams.tenantid + '/api/consignee/create', $scope.consignee).success(function(result) {
				if (result.success) {
					logger.logSuccess("Consignee Added!");
					ngDialog.close();
					$scope.bookingData.consignee = result.consigneecode;
					$scope.isconsignee = true;

				} else {
					logger.logError("Consignee Name Already Exist!");
				}
				/*$http.get($stateParams.tenantid + '/app/commonUtility/getCustomerList').success(function(data) {
					if (data != null && data.length > 0) {
						$scope.consigneeList = data;
					}
				});*/
			});

		};

		$scope.resetConsignee = function() {
			$scope.consignee = {
				consigneecode: '',
				blNo: '',
				consigname: '',
				consigaddress: '',
				consigcountry: '',
				consigtel: '',
				consigemail: '',
				consigtaxnumber: '',
				consigcustname: '',
				created_by: '',
				created_date: '',
				modified_by: '',
				modified_date: '',

			};

		}

		//=======================================================================================================================			

 
		
		 
    		$scope.$watch('bookingData.voyage', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined)
			 {
				
					$http.post($stateParams.tenantid + '/app/booking/getVsloperator?voyage=' + newValue).success(function(data) 
						{
 							 $scope.slotOperatorList = data.slotOperatorList;
							 
						});
                  
			}
		})
    	


		
		
		$scope.$watchCollection('[bookingData.etdsailDate,bookingData.pol,bookingData.slotServiceOptr,bookingData.dfFlag,bookingData.bookingType,bookingData.bookingSlotTill,bookingData.vesselOperator,bookingData.voyage]', function(newValue, oldValue) {
			if(!$scope.isEdit){
				if ($scope.bookingData.bookingType != null && $scope.bookingData.bookingType != '' && $scope.bookingData.bookingType != undefined) {
					if($scope.bookingData.bookingType == '1' || $scope.bookingData.bookingType == '6' || $scope.bookingData.bookingType == '7'){
					$scope.bookingData.pod='';
					}
	         
				}
				
				
				if ($scope.bookingData.etdsailDate != null && $scope.bookingData.etdsailDate != '' && $scope.bookingData.etdsailDate != undefined
					&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
					&& $scope.bookingData.bookingSlotTill != null && $scope.bookingData.bookingSlotTill != '' && $scope.bookingData.bookingSlotTill != undefined
					&& $scope.bookingData.slotServiceOptr != null && $scope.bookingData.slotServiceOptr != '' && $scope.bookingData.slotServiceOptr != undefined
					&& $scope.bookingData.vesselOperator != null && $scope.bookingData.vesselOperator != '' && $scope.bookingData.vesselOperator != undefined
					&& $scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined) {
	 

							$http.post($stateParams.tenantid + '/app/booking/CheckValidRate?bookingDate=' + $scope.bookingData.etdsailDate + '&pol=' + $scope.bookingData.pol + '&fpod=' + $scope.bookingData.bookingSlotTill + '&vesselService=' + $scope.bookingData.slotServiceOptr + '&operator=' + $scope.bookingData.vesselOperator +'&voyage=' +$scope.bookingData.voyage+'&bookingType=' +$scope.bookingData.bookingType).success(function(data) 
							{
								if (data.bookingCount > 0) {
									$scope.checkvalid = false;
									$scope.bookingData.feederCode = data.feederCode;
									$scope.bookingData.slotDtlCode = data.slotDtlCode;
	  							} else {
									$scope.checkvalid = true;
									logger.logError('No Valid Rate found for this port pair/Operator.Contact Capacity Executive to get rates field to proceed with booking !!');
									$scope.bookingData.vesselOperator = "";
									$scope.bookingData.slotServiceOptr = "";
								}
							});
							
							
							
	  			}
			}
			
		});
		 
			
 




		$scope.$watchCollection('[bookingData.fpod,bookingData.pod,bookingData.etasailDate]', function(newValue, oldValue) {

			if (
				$scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
				&& $scope.bookingData.etasailDate != null && $scope.bookingData.etasailDate != '' && $scope.bookingData.etasailDate != undefined
			) {


				var today = new Date();
				var dd = today.getDate();
				var mm = today.getMonth() + 1; //January is 0!

				var yyyy = today.getFullYear();
				if (dd < 10) {
					dd = '0' + dd;
				}
				if (mm < 10) {
					mm = '0' + mm;
				}

				var today = dd + '/' + mm + '/' + yyyy;
				var newdate = $scope.bookingData.etasailDate.split(" ");



				var dayDiff = (newdate[0]);

				$http.get($stateParams.tenantid + '/app/commonUtility/getConnectionVesselList1?fpod=' + $scope.bookingData.fpod + '&pod=' + $scope.bookingData.pod + '&etasailDate=' + dayDiff).success(function(data) {
					$scope.connectvesselList1 = data;


				})

			}


			if (
				$scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
				&& $scope.bookingData.etasailDate != null && $scope.bookingData.etasailDate != '' && $scope.bookingData.etasailDate != undefined
			) {


				var today = new Date();
				var dd = today.getDate();
				var mm = today.getMonth() + 1; //January is 0!

				var yyyy = today.getFullYear();
				if (dd < 10) {
					dd = '0' + dd;
				}
				if (mm < 10) {
					mm = '0' + mm;
				}

				var today = dd + '/' + mm + '/' + yyyy;
				var newdate = $scope.bookingData.etasailDate.split(" ");



				var dayDiff = (newdate[0]);

				$http.get($stateParams.tenantid + '/app/commonUtility/getConnectionVoyageList1?fpod=' + $scope.bookingData.fpod + '&pod=' + $scope.bookingData.pod + '&etasailDate=' + dayDiff).success(function(data) {
					$scope.connectvoyageList1 = data;


				})

			}






		});




		$scope.$watch('bookingData.connectvessel', function(newValue, oldValue) {
			if (newValue != null && newValue != '' && newValue != undefined) {
				$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
					$scope.vesselListConnect = data;

				});



			}

		});


		$scope.$watchCollection('[bookingData.voyage,bookingData.pod,bookingData.fpod]', function(newValue, oldValue) {
			if ($scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined

			) {

				$http.post($stateParams.tenantid + '/app/booking/getVoyagebasedExpotConnectVoyageVessel?pot=' + $scope.bookingData.pod + '&fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.bookingData.connectvessel = data.connectvessel;
				});

				$http.post($stateParams.tenantid + '/cim/transmonitor/getVoyagebasedExpotConnectVesselVoyage?pot=' + $scope.bookingData.pod + '&fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.vesselListConnect1 = data;
				});

				//voyage List
				$http.post($stateParams.tenantid + '/cim/transmonitor/getVoyagebasedExpotConnectVessel?pot=' + $scope.bookingData.pod + '&fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.vesselListConnect = data;
				});

			}
		});





		$scope.$watch('bookingData.connectvessel', function(newValue, oldValue) {
			if ($scope.bookingData.connectvessel != null && $scope.bookingData.connectvessel != '' && $scope.bookingData.connectvessel != undefined) {
				$http.post($stateParams.tenantid + '/app/booking/getConnectVoyage?connectvessel=' + $scope.bookingData.connectvessel).success(function(data) {

					$scope.bookingData.connectvoyage = data.connectvoyage;

				});



			}

		});





		$scope.$watch('bookingData.connectvesselEdit', function(newValue, oldValue) {
			if ($scope.bookingData.connectvesselEdit != null && $scope.bookingData.connectvesselEdit != '' && $scope.bookingData.connectvesselEdit != undefined


			) {

				$http.post($stateParams.tenantid + '/cim/transmonitor/getConnectVoyageEdit?connectvesselEdit=' + $scope.bookingData.connectvesselEdit).success(function(data) {
					$scope.vesselListConnect = data;
				});

			}

		});

 

		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {


				if ($scope.isEdit == false)
					if ($scope.bookingData.pol == $scope.bookingData.pol) {
						if ($scope.isEdit == false)


							ngDialog.close();
						ngDialog.open({
							template: 'vesselTimingPop',
							scope: $scope
						});
					}
			}




		});

		$http.post($stateParams.tenantid + '/app/commonUtility/getServiceOperator').success(function(data) {

			$scope.serviceList = data;


		});





		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.get($stateParams.tenantid + '/app/commonUtility/getporttogetDepot?pol=' + $scope.bookingData.pol).success(function(data) {
					$scope.portisoList = data;


				});

				$http.get($stateParams.tenantid + '/cim/transmonitor/getOriginList?pol=' + $scope.bookingData.pol).success(function(data) {
					$scope.originNewList = data;


				});
			}

		});


		$scope.finalDestList = [];
		
		$scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.get($stateParams.tenantid + '/cim/transmonitor/getDestinationList?fpod=' + $scope.bookingData.fpod).success(function(data) {
					$scope.finalDestList = data;

				});
			}

		});

 
		$scope.$watch('bookingData.destination', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.get($stateParams.tenantid + '/app/commonUtility/getDestTerminalList?destination=' + $scope.bookingData.destination).success(function(data) {
					$scope.terminalList = data;

				});
			}

		});

		//

		$scope.viewVesselTime = function(rowid, port) {


			var str = port;
			var res = [];
			var pol;
			var polseq;
			res = str.split("-");
			pol = res[0];
			polseq = res[1]

			window.open('/#/swifly/documentation/evn/vesseltiming/add?voyageId=' + rowid + '&portseq=' + polseq + '&port=' + pol);



		}







		$scope.$watchCollection('[bookingData.voyage,bookingData.pol]', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
			) {

				$http.post($stateParams.tenantid + '/app/booking/getSailing?voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {
					console.log("app/booking/getSailing",data);
					$scope.bookingData.etasailDate = data.etasailDate;
					$scope.bookingData.etdsailDate = data.etdsailDate;
					$scope.bookingData.cutoffDate = data.cutoffDate;


				});

			}
		});


		$scope.$watch('bookingData.voyage', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined


			)
				if ($scope.isEdit == true) {
					$http.post($stateParams.tenantid + '/app/booking/getSailing?voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {
						console.log("app/booking/getSailing",data);
						$scope.bookingData.etasaileditDate = data.etasailDate;
						$scope.bookingData.etdsaileditDate = data.etdsailDate;
						$scope.bookingData.cutoffDateedit = data.cutoffDate;

					});
				}

		});


		$scope.$watch('bookingData.pol', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
			)

				if ($scope.isEdit == true) {
					$http.post($stateParams.tenantid + '/app/booking/getSailing?voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {
						console.log("app/booking/getSailing",data);
						$scope.bookingData.etasaileditDate = data.etasailDate;
						$scope.bookingData.etdsaileditDate = data.etdsailDate;
						$scope.bookingData.cutoffDateedit = data.cutoffDate;

					});
				}

		});



		$scope.$watchCollection('[bookingData.vessel,bookingData.voyage]', function(newValue, oldValue) {
			if ($scope.bookingData.vessel != null && $scope.bookingData.vessel != '' && $scope.bookingData.vessel != undefined
				&& $scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined


			) {

				$http.post($stateParams.tenantid + '/app/booking/getVesselService?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
					$scope.bookingData.vesselService = data.vesselService;
				});


				$http.post($stateParams.tenantid + '/app/booking/getVesselSlotServiceList?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
					$scope.slotServiceList = data.slotServiceList;
					if(data.slotServiceList.length == 1){
						$scope.bookingData.slotServiceOptr = data.slotServiceList[0].id;
					}
					
				});

				/*  $http.post($stateParams.tenantid+ '/app/booking/getVesselOperator?vessel='+$scope.bookingData.vessel+'&voyage='+$scope.bookingData.voyage).success(function(data) {
				  $scope.bookingData.vesselOperator	 = data.vesselOperator;
				  });*/

				$http.post($stateParams.tenantid + '/app/booking/getVesselServiceDf?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
					$scope.bookingData.dfFlag = data.dfFlag;
				});

			}
		});



		$scope.$watch('bookingData.cutoffDate', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {

				console.log("newValue",newValue);
				
				if(newValue!='01/01/0001 00:00'){
					var momentDate1 = $scope.bookingData.cutoffDate.split(" ");
					console.log("momentDate1",momentDate1);
					var momentDate = momentDate1[0].split("/");
					console.log("momentDate",momentDate);

					var cutdate = new Date(
						momentDate[2],
						momentDate[1] - 1,
						momentDate[0]);
					console.log("cutdate",cutdate);

					var dd = cutdate.getDate() - 3;
					console.log("dd",dd);
					var mm = cutdate.getMonth() + 1;
					console.log("mm",mm);
					
					var yyyy = cutdate.getFullYear();
					console.log("yyyy",yyyy);
					
					if (dd < 10) {
						dd = '0' + dd
					}
					if (mm < 10) {
						mm = '0' + mm
					}
					var cutdate = dd + '/' + mm + '/' + yyyy;
					console.log("cutdate",cutdate);
					
					cutdate = cutdate + " " + momentDate1[1];
					console.log("cutdate",cutdate);
					$scope.bookingData.portgateinDate = cutdate;
					console.log("$scope.bookingData.portgateinDate",$scope.bookingData.portgateinDate);
				
				
				}
					
				
				
					
				
			}

		});




		$http.get($stateParams.tenantid+ '/app/commonUtility/getPortCode').success(function(data1) {
			 $scope.slotTillList= data1.commonUtilityBean;
		});


		$http.post($stateParams.tenantid + '/api/containerLeaseAgreementType/dropDownList').success(function(data) {

			$scope.currency = data.listCurrencyList;


		});

		$scope.$watch('bookingData.customer', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.post($stateParams.tenantid + '/app/booking/getCurrency?customer=' + $scope.bookingData.customer).success(function(data) {
					$scope.bookingData.exchangeRate = data.exchangeRate;
					$scope.bookingData.currency = data.currency;

				});
			}

		});

		$scope.ViewFlag = $location.search().ViewFlag;
		if ($scope.ViewFlag == undefined || $scope.ViewFlag == null || $scope.ViewFlag == "") {
			$scope.ViewFlag = false;
		}
		$scope.$watchCollection('[bookingData.voyage,bookingData.bookingType]', function(newValue, oldValue) {


			if ($scope.bookingData.bookingType == '1' || $scope.bookingData.bookingType == '6' || $scope.bookingData.bookingType == '7') {
				if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != undefined && $scope.bookingData.voyage != '') {

					if ($scope.isEdit == false) {


						// $http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByNextVoyage',$scope.bookingData.voyage).success(function(data) {

						$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByVoyage', $scope.bookingData.voyage).success(function(data) {
							$scope.fpodList = data;
						})

					}
				}


				if ($scope.isEdit == true) {

					$http.get($stateParams.tenantid + '/app/commonUtility/getonlyfpod?fpod=' + $scope.bookingData.fpod + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
						$scope.fpodList = data;
					})

				}


				$http.get($stateParams.tenantid + '/app/commonUtility/getPortDepot').success(function(data) {
					$scope.rPodList = data.commonUtilityBean;

				});

				$scope.bookingData.leg = '1';

			} else {

				var str = $scope.bookingData.pod;
				if ($scope.bookingData.pod != null && $scope.bookingData.pod != undefined && $scope.bookingData.pod != '') {
					var res = [];
					var pod;
					var podseq;

					res = str.split("-");
					pod = res[0];
					podseq = res[1];

				}

				var str = $scope.bookingData.fpod;
				if ($scope.bookingData.fpod != null && $scope.bookingData.fpod != undefined && $scope.bookingData.fpod != '') {

					var res = [];
					var fpod;
					var fpodseq;
					res = str.split("-");
					fpod = res[0];
					fpodseq = res[1];
				}
				if (fpod == pod) {
					$scope.bookingData.fpod = "";
					$scope.bookingData.pod = "";
				}

				if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != undefined && $scope.bookingData.voyage != '') {
					if ($scope.isEdit == false) {



						$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByVoyageNew', $scope.bookingData.voyage).success(function(data) {

							// $http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByNextVoyage',$scope.bookingData.voyage).success(function(data) {
							$scope.rPodList = data;

						})
					}

					if ($scope.isEdit == true) {

						$http.get($stateParams.tenantid + '/app/commonUtility/getonlyPod?pod=' + $scope.bookingData.pod + '&voyage=' + $scope.bookingData.voyage).success(function(data) {
							$scope.rPodList = data;

						})
					}

				}


				$http.get($stateParams.tenantid + '/app/commonUtility/getPortDepotOnlyTSHubs').success(function(data) {
					$scope.potlegList = data.commonUtilityBean;
				});


				if ($scope.isEdit == false) {

					//	  $http.get($stateParams.tenantid+ '/app/commonUtility/getPortDepot').success(function(data) {

					$http.get($stateParams.tenantid + '/app/commonUtility/getPortnotDepot').success(function(data) {

						$scope.fpodList = data.commonUtilityBean;
					});
				}



				if ($scope.isEdit == true) {

					$http.get($stateParams.tenantid + '/app/commonUtility/getonlyfpodtranshipment?fpod=' + $scope.bookingData.fpod + '&voyage=' + $scope.bookingData.voyage).success(function(data) {

						$scope.fpodList = data;
					});

				}
			}

		});


 


		$scope.display_limit = 50;

		$scope.increaseLimit = function() {
			if ($scope.display_limit < $scope.yearListVal.length) {
				$scope.display_limit += 50;
			}
		};
		$scope.logValidExgRateErrorMessage = "";


		;
		var generalObj = angular.copy($scope.bookingData, generalObj);
		var listVariable = Object.keys(generalObj);



		$scope.$watchCollection('bookingData', function(newVal, oldVal) {
			if (newVal != undefined) {
				var userSelected = $scope.getValueForSelect(listVariable, newVal, oldVal);
				if (angular.isDefined(userSelected)) {
					$scope.selectedDropDown(userSelected);
				}
			}
		}, true);



		$scope.getValueForSelect = function(listVariable, newValObj, oldValObj) {
			var singleDeclaredvariable = null;
			angular.forEach(listVariable, function(value) {
				if (newValObj[value] != oldValObj[value])
					singleDeclaredvariable = value;
			});
			return singleDeclaredvariable;
		}




		//$scope.isFeederCompanyCurrency=false;
		$scope.selectedDropDown = function(userSelected) {
			switch (userSelected) {
				case 'MloName':
					if ($scope.bookingData.mtyavailable == 'PFOR0004' ||
						$scope.bookingData.mtyavailable == 'PWAN0002') {
						$scope.bookingData.CurrencyCode = 'AED';
						$scope.bookingData.CurrencyName = 'AED';
						$scope.bookingData.ExchangeRate = 3.685;
						$scope.bookingData.fromCurrency = 3.660;
						$scope.bookingData.toCurrency = 3.686;
					} else if ($scope.bookingData.mtyavailable == 'PEVE0002' ||
						$scope.bookingData.mtyavailable == 'PUNI0027') {
						$scope.bookingData.CurrencyCode = 'AED';
						$scope.bookingData.CurrencyName = 'AED';
						$scope.bookingData.ExchangeRate = 3.67;
						$scope.bookingData.fromCurrency = 3.660;
						$scope.bookingData.toCurrency = 3.686;
					} else if ($scope.bookingData.mtyavailable == 'PACE0001') {
						$scope.bookingData.CurrencyCode = 'AED';
						$scope.bookingData.CurrencyName = 'AED';
						$scope.bookingData.ExchangeRate = 3.68;
						$scope.bookingData.fromCurrency = 3.660;
						$scope.bookingData.toCurrency = 3.686;
					}
					else {
						var index = $scope.getIndex($scope.emptyList, $scope.bookingData.mtyavailable);
						if (index != undefined) {

							$scope.bookingData.pol = $scope.mloList[index].CurrencyCode;
							$scope.bookingData.CurrencyName = $scope.mloList[index].CurrencyCode;
							if ($scope.sailingDate != '' && $scope.sailingDate != undefined) {
								$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.bookingData.CurrencyCode + '&sailingDate=' + $scope.sailingDate).success(function(data) {
									//$scope.bookingData.ExchangeRate=data;    
									;

									if (data.exchangeRate == '' || data.exchangeRate == null || data.exchangeRate == undefined) {
										$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.bookingData.CurrencyCode).success(function(data) {
											//$scope.bookingData.ExchangeRate=data;    
											;
											$scope.bookingData.ExchangeRate = data.exchangeRate;
											$scope.bookingData.fromCurrency = data.fromCurrency;
											$scope.bookingData.toCurrency = data.toCurrency;
										}).error(function(data) {
										});
									}
									else {
										//$scope.bookingData.ExchangeRate=data;                            
										$scope.bookingData.ExchangeRate = data.exchangeRate;
										$scope.bookingData.fromCurrency = data.fromCurrency;
										$scope.bookingData.toCurrency = data.toCurrency;
										$scope.exchagerateGIhdr($scope.bookingData.ExchangeRate);
									}

								}).error(function(data) {
								});
							} else {
								$http.get('app/commonUtility/getExchangeRateWithCurrencyByMaxDate?currencyCode=' + $scope.bookingData.CurrencyCode).success(function(data) {
									//$scope.bookingData.ExchangeRate=data;    
									;
									$scope.bookingData.ExchangeRate = data.exchangeRate;
									$scope.bookingData.fromCurrency = data.fromCurrency;
									$scope.bookingData.toCurrency = data.toCurrency;
								}).error(function(data) {
								});
							}

						}
					}

					break;
 
				case 'pol':

					var mtychk = $scope.bookingData.pol.split("-");
					$scope.mtyavailable = mtychk[0];
					$scope.dataList = ListService.getMloList($scope.mtyavailable);
					$scope.dataList.then(function(mloLists) {
						$scope.emptyList = mloLists;
						;
					});

					break;


			}
		}
 
		$scope.viewRow = function(customer) {
 			$window.open('/#/swifly/customer/View?custCode=' + customer);
 		};
 

		$scope.viewQuotation = function(quotation) {
 			$window.open('/#/swifly/master/inventory/ratequotation/view?ratequotationNo=' + quotation);
 		};

 


		$scope.fetch = function(pol) {

			var mtychk = $scope.bookingData.pol.split("-");
			$scope.mtyavailable = mtychk[0];

			var mtychk = $scope.bookingData.orgin.split("-");
			$scope.mtyavailable1 = mtychk[0];

			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.orgin != null && $scope.bookingData.orgin != '' && $scope.bookingData.orgin != undefined

			)


				$http.post($stateParams.tenantid + '/app/booking/getMtyAvailable?pol=' + $scope.bookingData.pol + '&orgin=' + $scope.bookingData.orgin).success(function(datas) {

					if ($scope.bookingData.pol != '') {
						if ($scope.bookingData.orgin != '') {

							if (datas.success == true) {

								if (datas.sealdtl.length > 0) {

									$scope.bookingData.popUpDtl = datas.sealdtl;
									ngDialog.close();
									ngDialog.open({
										template: 'views/operation/gateOut/bookingmty',
										scope: $scope,
										closeByEscape: true
									});


								} else {

									logger.logError("Containers not available in selected Depot");

								}



							} else {
								logger.logError("Error in Fetch");
							}

						}
						else {
							logger.logError("Please select  Origin");
						}

					}
					else {
						logger.logError("Please select  POL");
					}
				}).error(function(data) {
					logger.logError("Please try again");
				});

		}








		$scope.$watchCollection('[bookingData.pol,bookingData.pod]', function(newValue, oldValue) {
			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
			) {

				if ($scope.bookingData.pol == $scope.bookingData.pod) {
					logger.logError('POL and POT should be different!');
					$scope.bookingData.pol = "";
					$scope.bookingData.pod ="";
				}

			}
		});
 
		$scope.$watchCollection('[bookingData.pol,bookingData.fpod]', function(newValue, oldValue) {
			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
			) {

				if ($scope.ViewFlag == false)

					var str = $scope.bookingData.pol;
				var res = [];
				var pol;
				var polseq;
				res = str.split("-");
				pol = res[0];
				polseq = res[1];



				var str = $scope.bookingData.fpod;
				var res = [];
				var fpod;
				var fpodseq;
				res = str.split("-");
				fpod = res[0];
				fpodseq = res[1];

				if (Number(polseq) >= Number(fpodseq)) {
					logger.logError('FPOD Sequence should be greater than POL Sequence!');

				}

			}
		});




		$scope.$watchCollection('[bookingData.pol,bookingData.pod]', function(newValue, oldValue) {
			if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
			) {



				if ($scope.ViewFlag == false)
					var str = $scope.bookingData.pol;
				var res = [];
				var pol;
				var polseq;
				res = str.split("-");
				pol = res[0];
				polseq = res[1];



				var str = $scope.bookingData.pod;
				var res = [];
				var pod;
				var podseq;
				res = str.split("-");
				pod = res[0];
				podseq = res[1];

				if (Number(polseq) >= Number(podseq)) {
					logger.logError('POD Sequence should be greater than POL Sequence!');

				}

			}
		});


		$scope.$watchCollection('[bookingData.pod,bookingData.destination]', function(newValue, oldValue) {
			if ($scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined
				&& $scope.bookingData.destination != null && $scope.bookingData.destination != '' && $scope.bookingData.destination != undefined
			) {
				if (!$scope.isEdit) {
					var str = $scope.bookingData.pod;
					var res = [];
					var pod;
					var podseq;
					res = str.split("-");
					pod = res[0];
					podseq = [1];

					if (pod == $scope.bookingData.destination) {
						$scope.bookingData.bookingType = '1';
					}
					 
				}
			}
		});

		$scope.legCheckpod1 = true;
		$scope.legCheckpod2 = true;
		$scope.legCheckpod11 = true;
		$scope.legCheckpod33 = true;
		$scope.legCheckpod33 = true;
		$scope.legCheckpod44 = true;

		$scope.$watch('bookingData.leg', function(newValue, oldValue) {
			if ($scope.bookingData.leg != null && $scope.bookingData.leg != '' && $scope.bookingData.leg != undefined) {
				if ($scope.bookingData.leg == '1') {
					$scope.legCheckpod1 = true;
					$scope.legCheckpod11 = true;
					$scope.legCheckpod33 = true;
					$scope.legCheckpod44 = true;
					$scope.legCheckpod2 = true;
					$scope.legCheckpod3 = true;
					$scope.bookingData.pod1 = '';
					$scope.bookingData.pod2 = '';
					$scope.bookingData.pod3 = '';
				} else if ($scope.bookingData.leg == '2') {
					$scope.legCheckpod1 = false;
					$scope.legCheckpod11 = false;
				} else if ($scope.bookingData.leg == '3') {
					$scope.legCheckpod1 = false;
					$scope.legCheckpod11 = false;
					$scope.legCheckpod2 = false;
					$scope.legCheckpod33 = false;

				}
				else if ($scope.bookingData.leg == '4') {
					$scope.legCheckpod1 = false;
					$scope.legCheckpod11 = false;
					$scope.legCheckpod2 = false;
					$scope.legCheckpod33 = false;
					$scope.legCheckpod3 = false;
					$scope.legCheckpod44 = false;

				}
				else {
					$scope.legCheck = false;

				}

			}
		})

		$scope.$watch('bookingData.pod1', function(newValue, oldValue) {
			if ($scope.bookingData.pod1 != null && $scope.bookingData.pod1 != '' && $scope.bookingData.pod1 != undefined) {
				if ($scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined) {
					var str = $scope.bookingData.pod;
					var res = [];
					var pod;
					var podseq;
					res = str.split("-");
					pod = res[0];
					podseq = [1];

				}

				if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined) {
					var str = $scope.bookingData.pol;
					var res = [];
					var pol;
					var polseq;
					res = str.split("-");
					pol = res[0];
					polseq = [1];
				}


				if (pod == $scope.bookingData.pod1) {
					logger.logError('POD and POD1 should be different!');
					$scope.bookingData.pod1 = '';
				} else if (pol == $scope.bookingData.pod1) {
					logger.logError('POL and POD1 should be different!');
					$scope.bookingData.pod1 = '';
				} else if ($scope.bookingData.destination == $scope.bookingData.pod1) {
					logger.logError('Final Destination and POD1 should be different!');
					$scope.bookingData.destination = '';
				} else if ($scope.bookingData.pod2 == $scope.bookingData.pod1) {
					logger.logError('POD1 and POD2 should be different!');
					$scope.bookingData.pod1 = '';
				}



			}
		})


		$scope.$watch('bookingData.pod2', function(newValue, oldValue) {
			if ($scope.bookingData.pod2 != null && $scope.bookingData.pod2 != '' && $scope.bookingData.pod2 != undefined) {
				if ($scope.bookingData.pod != null && $scope.bookingData.pod != '' && $scope.bookingData.pod != undefined) {
					var str = $scope.bookingData.pod;
					var res = [];
					var pod;
					var podseq;
					res = str.split("-");
					pod = res[0];
					podseq = [1];

				}

				if ($scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined) {
					var str = $scope.bookingData.pol;
					var res = [];
					var pol;
					var polseq;
					res = str.split("-");
					pol = res[0];
					polseq = [1];
				}


				if ($scope.bookingData.pod1 == $scope.bookingData.pod2) {
					logger.logError('POD1 and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				} else if (pol == $scope.bookingData.pod2) {
					logger.logError('POL and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				} else if (pod == $scope.bookingData.pod2) {
					logger.logError('POD and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				} else if ($scope.bookingData.destination == $scope.bookingData.pod2) {
					logger.logError('Final Destination and POD2 should be different!');
					$scope.bookingData.pod2 = '';
				}
			}
		})


  
		
		//vessel list changed to get the vessel where schedule end date is greater than current date
		$http.get($stateParams.tenantid + '/app/booking/getVesselListNew').success(function(data) {
			$scope.vesselList = data;
		});
 
		$http.get($stateParams.tenantid + '/app/commonUtility/gettempList').success(function(data) {
			$scope.tempList = data;
		});
 
		$http.get($stateParams.tenantid + '/app/commonUtility/getEmptyRepoList').success(function(data) {
			$scope.repoList = data;
		});
	 

		$http.get($stateParams.tenantid + '/app/commonUtility/getVesselList').success(function(data) {
			$scope.connectvesselList = data;
		});


		$scope.$watch('bookingData.voyage', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit == false) {

					//$http.post($stateParams.tenantid+ '/app/commonUtility/getPortListByVoyage',newValue).success(function(data) {

					$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByNextVoyage',newValue).success(function(data) {
						$scope.polList = data;
					})
				}

				if ($scope.isEdit == true) {
					$http.get($stateParams.tenantid + '/app/commonUtility/getonlyPol?pol=' + $scope.bookingData.pol + '&voyage=' + $scope.bookingData.voyage).success(function(data) {

						$scope.polList = data;
					})
				}

				$http.post($stateParams.tenantid + '/app/commonUtility/getPortListByVoyage', newValue).success(function(data11) {
					$scope.podList = data11;
				})




			}
		})





		$http.get($stateParams.tenantid + '/app/commonUtility/getPort').success(function(data) {
			$scope.rPolList = data.commonUtilityBean;
			//$scope.rPodList = data.commonUtilityBean;
			$scope.destinationList = data.commonUtilityBean;
			$scope.licdList = data.commonUtilityBean;
			$scope.dicdList = data.commonUtilityBean;
			$scope.fromPortList = data.commonUtilityBean;
			$scope.toPortList = data.commonUtilityBean;
			$scope.rSwitchPortList = data.commonUtilityBean;
		});

		 
		
		//app/booking/getConsignee
		 setTimeout(function(){
		$('#consigCode').selectivity({
	        ajax : {
	            url : $stateParams.tenantid+'/app/booking/getConsignee',
	            dataType : 'json',
	            minimumInputLength : 5,
	            quietMillis : 250,
	            params : function(term, offset) {
	                return {
	                	consigcode : term,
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
	                console.log("cashbankreceipt")
	                 console.log(data)
	                return {
	                  
	                    results : data.lcbrBean,
	                    more : (offset + data.lcbrBean.length > data.total_count)
	                };
	            }
	        },
	        allowClear : true,
	        placeholder : ' ',
	        showSearchInputInDropdown : false,
	        templates : {
	            resultItem : function(item) {
	            	
	            	if(item.id!=null && item.id!=undefined && item.id != ''){
			    		
						$scope.receiptCode=item.id;
								      }
	                return (
	                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + decodeURI(escape(item.text)) + '</l>' + '</div>'
	                        );
	            }
	        }
	    }, 2000);
	 });
		 
		 setTimeout(function(){
				$('#notifyPartyId').selectivity({
			        ajax : {
			            url : $stateParams.tenantid+'/app/booking/getConsignee',
			            dataType : 'json',
			            minimumInputLength : 5,
			            quietMillis : 250,
			            params : function(term, offset) {
			                return {
			                	consigcode : term,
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
			                console.log("cashbankreceipt")
			                 console.log(data)
			                return {
			                  
			                    results : data.lcbrBean,
			                    more : (offset + data.lcbrBean.length > data.total_count)
			                };
			            }
			        },
			        allowClear : true,
			        placeholder : ' ',
			        showSearchInputInDropdown : false,
			        templates : {
			            resultItem : function(item) {
			            	
			            	if(item.id!=null && item.id!=undefined && item.id != ''){
					    		
								$scope.receiptCode=item.id;
										      }
			                return (
			                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + decodeURI(escape(item.text)) + '</l>' + '</div>'
			                        );
			            }
			        }
			    }, 2000);
			 });
		

		$http.post($stateParams.tenantid + '/app/dashboard/getUserObj').success(function(datas) {

			$scope.userDetails = datas;
			//alert($scope.userDetails.userId);
		}).error(function(datas) {
		});

		
		

		$http.get($stateParams.tenantid + '/app/commonUtility/getcustomerCodeOnlyList').success(function(data1) {
			$scope.mloList = data1;
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getCommodityList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.commodityList = data;
			}
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getVendorList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.agentList = data;
			}
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getContainerTypeList').success(function(data1) {
			$scope.containerTypeList = data1.containerTypeList;
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getPayerList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.payerList = data;
			}
		});

		$http.get($stateParams.tenantid + '/app/commonUtility/getStuffingList').success(function(data) {
			if (data != null && data.length > 0) {
				$scope.stuffingList = data;
			}
		});
		$scope.BLFlag = false;
		$scope.CROStatus = $location.search().croStatus;
		$scope.BLStatus = $location.search().blStatus;
		if ($scope.BLStatus != null && $scope.BLStatus != "" && $scope.BLStatus != undefined) {
			if ($scope.BLStatus == 'Pending') {
				$scope.BLFlag = false;


			} else {
				$scope.BLFlag = true;
			}

		}
		
		//Anbu changes
		
		 $scope.shipperListNew=[]; 
		  
		    $http.get($stateParams.tenantid+ '/api/outWard/getShipper').success(function(data4) {
		  	   $scope.shipperListNew = data4;

		 	   });
			   		   
			   
		    $scope.fetchSelectedShipperName = function($model,bookingData){
		  	       if($scope.shipperListNew.length>0){
		 	           angular.forEach($scope.shipperListNew, function(key,index){
		  	               if ($model === key.text){
		  	            	bookingData.actualShipper = key.shipperCode;  
		  	            	//bookingData.actualShipper = key.shipperCode;  
		 	               }else{
		 	            	 bookingData.actualShipper=$model;
		 	               }  
		 	           })
		 	             
		 	           
		 	       }else{
		 	    	  bookingData.actualShipper=$model;
		 	       }
		 	       return bookingData.actualShipper;
		 	     }
		

		$scope.editBooking = function(bookingNo, croStatus) {

			$scope.mloList = [];
			$scope.shipperList = [];
			$scope.consigneeList = [];
			$scope.fFrwdList = [];
			$scope.notifyPartyList = [];
			 

			$http.post($stateParams.tenantid + '/app/booking/edit', bookingNo).success(function(data) {
				$scope.bookingData = data.bookingBean;
				$scope.prevquoteNo = $scope.bookingData.quotation;
				//$scope.bookingData.actualShipper = $scope.bookingData.actualShipper;


				//  pol Split 
				var polvalid = $scope.bookingData.pol.split("-");
				$scope.polcheck = polvalid[0];
 	 

				if (data.bookingBean.freight == '1') {
					$scope.frightTerms = "Collect";
				} else if (data.bookingBean.freight == '2') {
					$scope.frightTerms = "Prepaid";
				} else if (data.bookingBean.freight == '3') {
					$scope.frightTerms = "Third Party Collect";
				} else {
					$scope.frightTerms = "";
				}

				if (data.bookingBean.otCharge == '1') {
					$scope.otherCharge = "Collect";
				} else if (data.bookingBean.otCharge == '2') {
					$scope.otherCharge = "Prepaid";
				} else if (data.bookingBean.otCharge == '3') {
					$scope.otherCharge = "Third Party Collect";
				} else {
					$scope.otherCharge = "";
				}
				if (data.bookingBean.bookingType == '1') {
					$scope.bookingType = "Collect";
				} else if (data.bookingBean.bookingType == '2') {
					$scope.bookingType = "Prepaid";
				} else if (data.bookingBean.bookingType == '3') {
					$scope.bookingType = "Third Party Collect";
				} else {
					$scope.bookingType = "";
				}

				if (data.bookingBean.gateoutStatus == "Completed") {
					$scope.value = true;
				} else if (data.bookingBean.gateoutStatus == "Pending") {
					$scope.value = false;
				}

				if ($scope.isEdit == true) {
					var val = $scope.bookingData.emptyRepo;
					var List = [{
						id: val,
						text: val
					}]
					$scope.repoList.push(List[0]);

				}



						    

				///POT4

				if (data.bookingBean.pod3 == null) {
					$scope.bookingData.pod3 = '';
				}


			});
		};

		$scope.$watch('bookingData.vessel', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '' && $scope.bookViaQt == false) {

				//changed to bring the voyoage where schedule date is greater than current date
				$http.post($stateParams.tenantid + '/app/booking/getVoyageListByVesselNew', newValue).success(function(data) {
					$scope.voyageList = data;
				});
			}
			if (newValue != null && newValue != undefined && newValue != '' && $scope.bookViaQt == true) {
				$http.post($stateParams.tenantid + '/app/booking/getVoyListByVsl?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod + '&ves=' + newValue).success(function(data) {
					$scope.voyageList = data.voyList;
				})
			}
		});


		$scope.$watch('bookingData.connectvessel', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
					$scope.voyageListConnect = data;
				});
			}

		});


		$http.post($stateParams.tenantid + '/app/booking/getUAEPort').success(function(data) {
 			$scope.UAEport = data.portList;

		});
 
		/*$scope.$watchCollection('[bookingData.vessel,bookingData.voyage,bookingData.pol]', function(newValue, oldValue) {
			if ($scope.bookingData.vessel != null && $scope.bookingData.vessel != '' && $scope.bookingData.vessel != undefined
				&& $scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined) {
				if ($scope.isEdit != true) {
					$http.post($stateParams.tenantid + '/app/booking/CheckETADate?vessel=' + $scope.bookingData.vessel + '&voyage=' + $scope.bookingData.voyage + '&pol=' + $scope.bookingData.pol).success(function(data) {
						if (data.checkvalue == true) {
							$scope.check = false;
						} else {
							$scope.check = true;
							logger.logError('ETA Date should be greater than Booking Date !!');
						}

					});
				}
			}
		});*/



		
		$http.post($stateParams.tenantid + '/app/booking/getContainerType').success(function(data) {
 			$scope.conTypeList = data;


		});

		$http.post($stateParams.tenantid + '/app/booking/getChargeType').success(function(data) {
 			$scope.chargeTypeList = data;


		});

		$scope.$watch('bookingData.freight', function(newValue, oldValue) {
			if ($scope.bookingData.freight != '' &&
				$scope.bookingData.freight != undefined &&
				$scope.bookingData.freight != null) {

				if ($scope.bookingData.freight == 2) {
					for (var k = 0; k < $scope.bookingData.quotationDtl.length; k++) {
						$scope.bookingData.quotationDtl[k].payAt = $scope.bookingData.pol;
					}

				}
				else {
					for (var k = 0; k < $scope.bookingData.quotationDtl.length; k++) {
						$scope.bookingData.quotationDtl[k].payAt = $scope.bookingData.destination;
					}
				}

			}

		})
		$scope.quotationdetailtab = true;
		$scope.$watch('bookingData.quotation', function(newValue, oldValue) {
			// if($scope.isEdit != true){
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit != true) {


					$http.post($stateParams.tenantid + '/app/booking/getQuoteValid', newValue).success(function(dat) {
						$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);
						 
						
						 
						$scope.bookingData.bookingType2 = dat.quoteBean.bookType1;
						$scope.bookingData.bookingType3 = dat.quoteBean.bookType2;
						$scope.bookingData.bookingType4  = dat.quoteBean.bookType3;
						$scope.bookingData.bookingType5  = dat.quoteBean.bookType4;
 
   $scope.bookingData.originAgent= dat.quoteBean.originAgent;
	        $scope.bookingData.polAgent= dat.quoteBean.polAgent;
	       $scope.bookingData. potAgent= dat.quoteBean.potAgent;
	        $scope.bookingData.pot1Agent= dat.quoteBean.pot1Agent;
	        $scope.bookingData.pot2Agent= dat.quoteBean.pot2Agent;
	        $scope.bookingData.pot4Agent= dat.quoteBean.pot4Agent;
	        $scope.bookingData.podAgent= dat.quoteBean.podAgent;
	        $scope.bookingData.destAgent= dat.quoteBean.destAgent;
         $scope.bookingData.orginAgentName= dat.quoteBean.orginAgentName;
	     $scope.bookingData.polAgentName= dat.quoteBean.polAgentName;
	     $scope.bookingData.potAgentName= dat.quoteBean.potAgentName;
	   $scope.bookingData. pot1AgentName= dat.quoteBean.pot1AgentName;
	   $scope.bookingData. pot2AgentName= dat.quoteBean.pot2AgentName;
	    $scope.bookingData.pot4AgentName= dat.quoteBean.pot4AgentName;
	  $scope.bookingData.podAgentName=    dat.quoteBean.podAgentName;
	  $scope.bookingData.destAgentName=   dat.quoteBean.destAgentName;
	  
						var requestDtAry = $scope.bookingData.quotationDate.split('/');
						var oldDateAry = $scope.bookingData.etdsailDate.split('/');

						var requestDtObj = new Date(
							requestDtAry[2],
							requestDtAry[1] - 1,
							requestDtAry[0]);
						var oldDateObj = new Date(
							oldDateAry[2].substring(0, 4),
							oldDateAry[1] - 1,
							oldDateAry[0]);



						if (requestDtObj >= oldDateObj) {

							$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
							$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
							$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
							$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
							$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
							$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
							$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType); 
							$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
							
							if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
								$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
							}
							if ($scope.isEdit == false && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
								$scope.bookingData.boxData = angular.copy(dat.boxList);
							}
							
							if ($scope.isEdit == false && dat.contTypeList != null && dat.contTypeList != undefined && dat.contTypeList != '' && dat.contTypeList.length > 0) {
								$scope.conTypeList = dat.contTypeList;
							}
							
							if ($scope.isEdit == false && dat.commodityTypeList != null && dat.commodityTypeList != undefined && dat.commodityTypeList != '' && dat.commodityTypeList.length > 0) {
								$scope.commodityList = dat.commodityTypeList;
							}
							//console.log('$scope.bookingData.boxData', $scope.bookingData.boxData)
							//$scope.check = false;
							$scope.checkvalid = false;


							var len = $scope.bookingData.boxData.length;
							for (var i = 0; i < len; i++) {
								 
							}
							if ($scope.bookViaQt == true) {
								$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
								$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
								$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
								$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
								$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

								$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
									$scope.vesselList = data.vesselList;
								})
							}

						} else {
							//$scope.check = true;
							$scope.checkvalid = true;
							$scope.bookingData.quotation = '';
							logger.logError('Please get the Rate revalidated from Pricing to match Sailing Date..');
						}



					});
				}
				if ($scope.isEdit == true) {

					if ($scope.prevquoteNo != $scope.bookingData.quotation) {

						$http.post($stateParams.tenantid + '/app/booking/getQuoteValidEdit?quote=' + $scope.bookingData.quotation + '&bookingNo=' + $scope.bookingData.bookingNo).success(function(dat) {

							$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);

							var requestDtAry = $scope.bookingData.quotationDate.split('/');
							var oldDateAry = $scope.bookingData.etdsailDate.split('/');

							var requestDtObj = new Date(
								requestDtAry[2],
								requestDtAry[1] - 1,
								requestDtAry[0]);
							var oldDateObj = new Date(
								oldDateAry[2].substring(0, 4),
								oldDateAry[1] - 1,
								oldDateAry[0]);

							if (requestDtObj >= oldDateObj) {

								$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);
								$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
								$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
								$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
								$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
								$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
								$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
								$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType);
								$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
								
								/*//Anbu new added
								$scope.bookingData.bookingType2 = angular.copy(dat.quoteBean.bookType2);
								$scope.bookingData.bookingType3 = angular.copy(dat.quoteBean.bookType3);
								$scope.bookingData.bookingType4 = angular.copy(dat.quoteBean.bookType4);*/
								
								$scope.bookingData.bookingType2 = dat.quoteBean.bookType1;
								$scope.bookingData.bookingType3 = dat.quoteBean.bookType2;
								$scope.bookingData.bookingType4  = dat.quoteBean.bookType3;
								$scope.bookingData.bookingType5  = dat.quoteBean.bookType4;
								  $scope.bookingData.originAgent= dat.quoteBean.originAgent;
	        $scope.bookingData.polAgent= dat.quoteBean.polAgent;
	       $scope.bookingData. potAgent= dat.quoteBean.potAgent;
	        $scope.bookingData.pot1Agent= dat.quoteBean.pot1Agent;
	        $scope.bookingData.pot2Agent= dat.quoteBean.pot2Agent;
	        $scope.bookingData.pot4Agent= dat.quoteBean.pot4Agent;
	        $scope.bookingData.podAgent= dat.quoteBean.podAgent;
	        $scope.bookingData.destAgent= dat.quoteBean.destAgent;
         $scope.bookingData.orginAgentName= dat.quoteBean.orginAgentName;
	     $scope.bookingData.polAgentName= dat.quoteBean.polAgentName;
	     $scope.bookingData.potAgentName= dat.quoteBean.potAgentName;
	   $scope.bookingData. pot1AgentName= dat.quoteBean.pot1AgentName;
	   $scope.bookingData. pot2AgentName= dat.quoteBean.pot2AgentName;
	    $scope.bookingData.pot4AgentName= dat.quoteBean.pot4AgentName;
	  $scope.bookingData.podAgentName=    dat.quoteBean.podAgentName;
	  $scope.bookingData.destAgentName=   dat.quoteBean.destAgentName;
								
								
								//
								
								
								if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
									$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
								}
								if ($scope.isEdit == true && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
									$scope.bookingData.boxData = angular.copy(dat.boxList);
								}
								if ($scope.isEdit == true && dat.contTypeList != null && dat.contTypeList != undefined && dat.contTypeList != '' && dat.contTypeList.length > 0) {
									$scope.conTypeList = dat.contTypeList;
								}
								
								if ($scope.isEdit == true && dat.commodityTypeList != null && dat.commodityTypeList != undefined && dat.commodityTypeList != '' && dat.commodityTypeList.length > 0) {
									$scope.commodityList = dat.commodityTypeList;
								}


								if ($scope.bookViaQt == true) {
									$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
									$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
									$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
									$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
									$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

									$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
										$scope.vesselList = data.vesselList;
									})
								}

							} else {
								//$scope.check = true;
								$scope.checkvalid = true;
								$scope.bookingData.quotation = '';
								logger.logError('Please get the Rate revalidated from Pricing to match Sailing Date..');
							}


						});
					}
					 
				}






				$http.post($stateParams.tenantid + '/app/quotation/edit', newValue).success(function(datas) {
					$scope.bookingData.quotationDtl = datas.lQuotationBean;
					$scope.bookingData.totalList = datas.totalList;
					$scope.bookingData.quotationDate = datas.seaQuotationBean.validTill;
				}).error(function(datas) {

				});

			} else {
				$scope.bookingData.quotationDate = '';
				$scope.bookingData.freeDays = 0;
				$scope.bookingData.polfreeDays = 0;

			}

		});




		$scope.quotationEditChange = function(quotationNo) {

			if ($scope.isEdit == true) {
				$http.post($stateParams.tenantid + '/app/booking/getQuoteValidEdit?quote=' + $scope.bookingData.quotation + '&bookingNo=' + $scope.bookingData.bookingNo).success(function(dat) {
					$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);

					$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
					$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
					$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
					$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
					$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
					$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
					$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType);
					$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
 
					$scope.bookingData.bookingType2 = angular.copy(dat.quoteBean.bookType1);
					$scope.bookingData.bookingType3 = angular.copy(dat.quoteBean.bookType2);
					$scope.bookingData.bookingType4 = angular.copy(dat.quoteBean.bookType3);
					$scope.bookingData.bookingType5  = dat.quoteBean.bookType4;
					  $scope.bookingData.originAgent= dat.quoteBean.originAgent;
	        $scope.bookingData.polAgent= dat.quoteBean.polAgent;
	       $scope.bookingData. potAgent= dat.quoteBean.potAgent;
	        $scope.bookingData.pot1Agent= dat.quoteBean.pot1Agent;
	        $scope.bookingData.pot2Agent= dat.quoteBean.pot2Agent;
	        $scope.bookingData.pot4Agent= dat.quoteBean.pot4Agent;
	        $scope.bookingData.podAgent= dat.quoteBean.podAgent;
	        $scope.bookingData.destAgent= dat.quoteBean.destAgent;
         $scope.bookingData.orginAgentName= dat.quoteBean.orginAgentName;
	     $scope.bookingData.polAgentName= dat.quoteBean.polAgentName;
	     $scope.bookingData.potAgentName= dat.quoteBean.potAgentName;
	   $scope.bookingData. pot1AgentName= dat.quoteBean.pot1AgentName;
	   $scope.bookingData. pot2AgentName= dat.quoteBean.pot2AgentName;
	    $scope.bookingData.pot4AgentName= dat.quoteBean.pot4AgentName;
	  $scope.bookingData.podAgentName=    dat.quoteBean.podAgentName;
	  $scope.bookingData.destAgentName=   dat.quoteBean.destAgentName;
								

					//
					
					if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
						$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
					}
					if ($scope.isEdit == true && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
						$scope.bookingData.boxData = angular.copy(dat.boxList);
					}

					if (dat.contTypeList != null && dat.contTypeList != undefined && dat.contTypeList != '' && dat.contTypeList.length > 0) {
						$scope.conTypeList = dat.contTypeList;
					}
					
					if (dat.commodityTypeList != null && dat.commodityTypeList != undefined && dat.commodityTypeList != '' && dat.commodityTypeList.length > 0) {
						$scope.commodityList = dat.commodityTypeList;
					}

					if ($scope.bookViaQt == true) {
						$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
						$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
						//$scope.bookingData.destination = angular.copy(dat.quoteBean.pod);
						$scope.bookingData.destination = angular.copy(dat.quoteBean.rrdesination);
						$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
						$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

						$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
							$scope.vesselList = data.vesselList;
						})
					}
				});
			}

		}



		$scope.$watch('bookingData.quotation', function(newValue, oldValue) {
			// if($scope.isEdit != true){
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit == true) {
					$http.post($stateParams.tenantid + '/app/booking/getQuoteValid', newValue).success(function(dat) {
						$scope.bookingData.quotationDate = angular.copy(dat.quoteBean.validTill);
						$scope.bookingData.freeDays = angular.copy(dat.quoteBean.freeDays);
						$scope.bookingData.polfreeDays = angular.copy(dat.quoteBean.polfreeDays);
						//Anbu new change
						if (dat.commodityTypeList != null && dat.commodityTypeList != undefined && dat.commodityTypeList != '' && dat.commodityTypeList.length > 0) {
							$scope.bookingData.commodity = dat.commodityTypeList;
						}else{
							$scope.bookingData.commodity = angular.copy(dat.quoteBean.commodity);
						}
						//
						$scope.bookingData.freight = angular.copy(dat.quoteBean.freight);
						$scope.bookingData.otCharge = angular.copy(dat.quoteBean.otCharge);
						$scope.bookingData.soc = angular.copy(dat.quoteBean.soc);
						$scope.bookingData.detentionTariffType = angular.copy(dat.quoteBean.detentionTariffType);
						$scope.bookingData.haulageType = angular.copy(dat.quoteBean.haulageType);
						 
						$scope.bookingData.bookingType2 = angular.copy(dat.quoteBean.bookType1);
						$scope.bookingData.bookingType3 = angular.copy(dat.quoteBean.bookType2);
						$scope.bookingData.bookingType4 = angular.copy(dat.quoteBean.bookType3);
						$scope.bookingData.bookingType5  = dat.quoteBean.bookType4;
			 /*$scope.bookingData.originAgent= dat.quoteBean.originAgent;
	        $scope.bookingData.polAgent= dat.quoteBean.polAgent;
	       $scope.bookingData. potAgent= dat.quoteBean.potAgent;
	        $scope.bookingData.pot1Agent= dat.quoteBean.pot1Agent;
	        $scope.bookingData.pot2Agent= dat.quoteBean.pot2Agent;
	        $scope.bookingData.pot4Agent= dat.quoteBean.pot4Agent;
	        $scope.bookingData.podAgent= dat.quoteBean.podAgent;
	        $scope.bookingData.destAgent= dat.quoteBean.destAgent;
         $scope.bookingData.orginAgentName= dat.quoteBean.orginAgentName;
	     $scope.bookingData.polAgentName= dat.quoteBean.polAgentName;
	     $scope.bookingData.potAgentName= dat.quoteBean.potAgentName;
	   $scope.bookingData. pot1AgentName= dat.quoteBean.pot1AgentName;
	   $scope.bookingData. pot2AgentName= dat.quoteBean.pot2AgentName;
	    $scope.bookingData.pot4AgentName= dat.quoteBean.pot4AgentName;
	  $scope.bookingData.podAgentName=    dat.quoteBean.podAgentName;
	  $scope.bookingData.destAgentName=   dat.quoteBean.destAgentName;*/
								
						//
						
						if (dat.quoteBean.origin != null && dat.quoteBean.origin != undefined && dat.quoteBean.origin != '') {
							$scope.bookingData.origin = angular.copy(dat.quoteBean.origin);
						}
						if ($scope.isEdit == false && dat.boxList != null && dat.boxList != undefined && dat.boxList != '' && dat.boxList.length > 0) {
							$scope.bookingData.boxData = angular.copy(dat.boxList);
						}
						
						if (dat.contTypeList != null && dat.contTypeList != undefined && dat.contTypeList != '' && dat.contTypeList.length > 0) {
							$scope.conTypeList = dat.contTypeList;
						}

						if (dat.commodityTypeList != null && dat.commodityTypeList != undefined && dat.commodityTypeList != '' && dat.commodityTypeList.length > 0) {
							$scope.commodityList = dat.commodityTypeList;
						}
 
						var len = $scope.bookingData.boxData.length;
						for (var i = 0; i < len; i++) {

 
						}
					 



						if ($scope.bookViaQt == true) {
							$scope.bookingData.pol = angular.copy(dat.quoteBean.pol);
							$scope.bookingData.pod = angular.copy(dat.quoteBean.pod);
 							$scope.bookingData.destination = angular.copy(dat.quoteBean.rrdesination);
							$scope.bookingData.customer = angular.copy(dat.quoteBean.customer);
							$scope.bookingData.customerName = angular.copy(dat.quoteBean.customer1);

							$http.post($stateParams.tenantid + '/app/booking/getVesselList?pol=' + $scope.bookingData.pol + '&pod=' + $scope.bookingData.pod).success(function(data) {
								$scope.vesselList = data.vesselList;
							})
						}
					});
				}
				$http.post($stateParams.tenantid + '/app/quotation/edit', newValue).success(function(datas) {
					$scope.bookingData.quotationDtl = datas.lQuotationBean;
					$scope.bookingData.totalList = datas.totalList;
					$scope.bookingData.quotationDate = datas.seaQuotationBean.validTill;
				}).error(function(datas) {

				});

			} else {
				$scope.bookingData.quotationDate = '';
				$scope.bookingData.freeDays = 0;
				$scope.bookingData.polfreeDays = 0;

			}

		});





		$scope.approveBooking = function(bookingForm) {
			var rbDraft = {
				bookingBean: $scope.bookingData
			}
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				$http.post($stateParams.tenantid + '/app/booking/approve', rbDraft).success(function(result) {
					if (result.success) {
						logger.logSuccess("Approved Successfully!");
						// logger.logSuccess(result.message);


						$scope.cancel();
					} else {
						logger.logError(result.message);
					}
				});

			}
		};


		$scope.$watchCollection('[bookingData.voyage,bookingData.orgin,bookingData.pol,bookingData.customer,bookingData.pod,bookingData.pod1,bookingData.pod2,bookingData.fpod,bookingData.pod3,bookingData.destination,bookingData.bookingType]', function(newValue, oldValue) {
			if ($scope.bookingData.voyage != null && $scope.bookingData.voyage != '' && $scope.bookingData.voyage != undefined
				&& $scope.bookingData.orgin != null && $scope.bookingData.orgin != '' && $scope.bookingData.orgin != undefined
				&& $scope.bookingData.pol != null && $scope.bookingData.pol != '' && $scope.bookingData.pol != undefined
				&& $scope.bookingData.fpod != null && $scope.bookingData.fpod != '' && $scope.bookingData.fpod != undefined
				&& $scope.bookingData.customer != null && $scope.bookingData.customer != '' && $scope.bookingData.customer != undefined
				&& $scope.bookingData.destination != null && $scope.bookingData.destination != '' && $scope.bookingData.destination != undefined
				&& $scope.bookingData.bookingType != null && $scope.bookingData.bookingType != '' && $scope.bookingData.bookingType != undefined

			) {
				if ($scope.isEdit != true) {
					$http.post($stateParams.tenantid + '/app/booking/getQuote?orgin=' + $scope.bookingData.orgin + '&pol=' + $scope.bookingData.pol + '&mlo=' + $scope.bookingData.customer + '&pod=' + $scope.bookingData.pod + '&pod1=' + $scope.bookingData.pod1 + '&pod2=' + $scope.bookingData.pod2 + '&pod3=' + $scope.bookingData.pod3 + '&fpod=' + $scope.bookingData.fpod + '&destination=' + $scope.bookingData.destination + '&voyage=' + $scope.bookingData.voyage + '&bookingType=' + $scope.bookingData.bookingType).success(function(data) {
						if (data != null && data != undefined && data.quoteList != null && data.quoteList != undefined && data.quoteList.length > 0) {
							$scope.quotationList = data.quoteList;
						} else {
							$scope.quotationList = [];
							$scope.bookingData.quotationDate = '';
							$scope.bookingData.freeDays = '';
							$scope.bookingData.freight = '';
							$scope.bookingData.otCharge = '';
							logger.logError("No quote available!");
						}

					});
				} else {
					$http.post($stateParams.tenantid + '/app/booking/getQuoteEdit?orgin=' + $scope.bookingData.orgin + '&pol=' + $scope.bookingData.pol + '&mlo=' + $scope.bookingData.customer + '&pod=' + $scope.bookingData.pod + '&pod1=' + $scope.bookingData.pod1 + '&pod2=' + $scope.bookingData.pod2 + '&pod3=' + $scope.bookingData.pod3 + '&fpod=' + $scope.bookingData.fpod + '&destination=' + $scope.bookingData.destination + '&bookingNo=' + $scope.bookingData.bookingNo + '&voyage=' + $scope.bookingData.voyage + '&bookingType=' + $scope.bookingData.bookingType).success(function(data) {
						if (data != null && data != undefined && data.quoteList != null && data.quoteList != undefined && data.quoteList.length > 0) {
							$scope.quotationList = data.quoteList;
						} else {
							$scope.quotationList = [];
							logger.logError("No quote available!");
						}

					});
				}
			} else {
				$scope.quotationList = [];
			}
		});

		$scope.$watch('bookingData.customer', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit != true)
					$scope.bookingData.shipper = newValue
			}
		});
		
	 
		$scope.$watch('bookingData.fpod', function(newValue, oldValue) {
			if (newValue != null && newValue != undefined && newValue != '') {
				if ($scope.isEdit != true) {
					//$scope.bookingData.destination = newValue
					$http.get($stateParams.tenantid + '/cim/transmonitor/getDestinationList?fpod=' + newValue).success(function(data) {
						$scope.bookingData.destination = data;

					});
				}
			} else {
				$scope.bookingData.destination = '';
			}
		});
		
	

		var bookingNo = $location.search().bookingNo;
		var quotationNoCR = $location.search().quotationNoCR;
		if (bookingNo == null || bookingNo == undefined) {
			$scope.isEdit = false;
			//						$scope.getOnloadList();
		} else {
			$scope.isEdit = true;
			$scope.editBooking(bookingNo);
		}

		if (quotationNoCR != null && quotationNoCR != undefined && quotationNoCR != '') {
			$scope.bookingData.quotation = angular.copy(quotationNoCR);
			$scope.bookViaQt = true;
		}
 
		
		
//Anbu Booking Copy
		
	
		$scope.BookingCopy = function(bookingNo) {
			$scope.bookingData.bookingDate=today;
		$scope.copybookingNo = $location.search().bookingNo;
		if($scope.copybookingNo != null && $scope.copybookingNo != ""){
			$scope.copy = true;
			$http.post($stateParams.tenantid + '/app/booking/edit', $scope.copybookingNo).success(function(data) {
				$scope.bookingData = data.bookingBean;
				$scope.prevquoteNo = $scope.bookingData.quotation;


				//  pol Split 
				var polvalid = $scope.bookingData.pol.split("-");
				$scope.polcheck = polvalid[0];
 	 

				if (data.bookingBean.freight == '1') {
					$scope.frightTerms = "Collect";
				} else if (data.bookingBean.freight == '2') {
					$scope.frightTerms = "Prepaid";
				} else if (data.bookingBean.freight == '3') {
					$scope.frightTerms = "Third Party Collect";
				} else {
					$scope.frightTerms = "";
				}

				if (data.bookingBean.otCharge == '1') {
					$scope.otherCharge = "Collect";
				} else if (data.bookingBean.otCharge == '2') {
					$scope.otherCharge = "Prepaid";
				} else if (data.bookingBean.otCharge == '3') {
					$scope.otherCharge = "Third Party Collect";
				} else {
					$scope.otherCharge = "";
				}
				if (data.bookingBean.bookingType == '1') {
					$scope.bookingType = "Collect";
				} else if (data.bookingBean.bookingType == '2') {
					$scope.bookingType = "Prepaid";
				} else if (data.bookingBean.bookingType == '3') {
					$scope.bookingType = "Third Party Collect";
				} else {
					$scope.bookingType = "";
				}

				if (data.bookingBean.gateoutStatus == "Completed") {
					$scope.value = true;
				} else if (data.bookingBean.gateoutStatus == "Pending") {
					$scope.value = false;
				}

				if ($scope.isEdit == true) {
					var val = $scope.bookingData.emptyRepo;
					var List = [{
						id: val,
						text: val
					}]
					$scope.repoList.push(List[0]);

				}

				///POT4

				if (data.bookingBean.pod3 == null) {
					$scope.bookingData.pod3 = '';
				}


			});
			
		}
	}
		
		

		$scope.reset = function() {
			$scope.deleteIds = [];
			if ($scope.isEdit == true) {
				$scope.editBooking(bookingNo);
			} else if ($scope.bookViaQt == true) {

				$scope.bookingData = {
					bookingId: '',
					bookingNo: '',
					bookingDate: today,
					origin: '',
					vessel: '',
					voyage: '',
					pol: '',
					customer: '',
					invtocustomer: '',
					invtocustomerName: '',
					customerName: '',
					pod: '',
					quotation: '',
					destination: '',
					service: 'COC',
					payer: '',
					line: '',
					agent: '',
					quotationDate: '',
					agentParty: '',
					shipper: '',
					consignee: '',
					fforwarder: '',
					notifyParty: '',
					leg: '',
					pod1: '',
					facParty: '',
					irbParty: '',
					cha: '',
					stuffing: '',
					rLicd: '',
					rPol: '',
					rPod: '',
					rDicd: '',
					rSwitchAgent: '',
					rSwitchPort: '',
					carriageBy: '',
					freeDays: 0,
					remarks: '',
					otCharge: '',
					freight: '',
					haulageType:'',
					//									tsData : [],
					boxData: [],
					addchargeData: [],
					//									jobData : [],
					//									chrgData : [],
					//									cntrData : []
					routingData: [],
					hsCode: ''


				};

				$scope.bookingData.quotation = angular.copy(quotationNoCR);
			} else {
				$scope.bookingData = {
					bookingId: '',
					bookingNo: '',
					bookingDate: today,
					origin: '',
					vessel: '',
					voyage: '',
					pol: '',
					customer: '',
					invtocustomer: '',
					invtocustomerName: '',
					customerName: '',
					pod: '',
					quotation: '',
					destination: '',
					service: 'COC',
					payer: '',
					line: '',
					leg: '',
					pod1: '',
					agent: '',
					quotationDate: '',
					agentParty: '',
					shipper: '',
					consignee: '',
					fforwarder: '',
					notifyParty: '',
					facParty: '',
					irbParty: '',
					cha: '',
					stuffing: '',
					rLicd: '',
					rPol: '',
					rPod: '',
					rDicd: '',
					rSwitchAgent: '',
					rSwitchPort: '',
					carriageBy: '',
					freeDays: 0,
					polfreeDays: 0,
					remarks: '',
					otCharge: '',
					freight: '',
					soc: '',
					haulageType:'',
					boxData: [],
					addchargeData: [],
					routingData: [],
					hsCode: ''


				};
			}
		}

		//					$scope.addTsRow = function(){
		//						$scope.bookingData.tsData.push( $scope.tempTsData);
		//					}

		$scope.addBxRow = function() {
			var tempBoxData = {
				bookingDtlId: '',
				cntrType: '',
				noOfBox: '',
				commodity: '',
				hazardous: false,
				flexi: false,
				isOog: false,
				isSoc: false,
				temp: '',
				vent: '',
				humidity: '',
				grossWgt:''
			}
			$scope.bookingData.boxData.push(tempBoxData);
		}

		$scope.addBxRow();

		$scope.addRtRow = function() {
			var tempRtData = {
				bookingRoutingId: '',
				fromPort: '',
				toPort: '',
				throughSlot: '',
				vessel: '',
				voyage: '',
				eta: '',
				etd: '',
				status: '',
				rVesselList: $scope.vesselList,
				rVoyageList: []
			}
			$scope.bookingData.routingData.push(tempRtData);
		}

		//					$scope.addCredRowJB = function(){
		//						$scope.bookingData.jobData.push( $scope.tempJobData);
		//					}
		//					
		//					$scope.addCredRowCh = function(){
		//						$scope.bookingData.chrgData.push( $scope.tempChrgData);
		//					}

		$scope.addCredRowCD = function() {
			var tempCntrData = {
				bookingCntrId: '',
				cntrType: '',
				cntrNo: '',
				sealNo: '',
				dropOffMode: '',
				isDG: false,
				isReefer: false,
				isFlexi: false,
				isOOG: false,
				isSoc: false
			}
			$scope.bookingData.cntrData.push(tempCntrData);
		}

		//////////////Delete ROW////////////////////////////


		$scope.removeBxRow = function() {
			var count = 0;
			ngDialog.openConfirm().then(function() {
				//if ($scope.isEdit == false) {
					var tmpDelList = [];

					for (var i = $scope.bookingData.boxData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.boxData[i].select == true) {
							count++;
							tmpDelList.push($scope.bookingData.boxData[i]);
							$scope.bookingData.boxData.splice(i, 1);
						}
					}
					if (count > 0) {
						logger.logSuccess('Deleted Successfully');
					} else {
						logger.logError('Please select the row to delete!');
					}
				 
			})
		}


		$scope.removeRtRow = function() {

			ngDialog.openConfirm().then(function() {
				if ($scope.isEdit == false) {
					var tmpDelList = [];
					for (var i = $scope.bookingData.routingData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.routingData[i].selectRt == true) {
							tmpDelList.push($scope.bookingData.routingData[i]);
							$scope.bookingData.routingData.splice(i, 1);
						}
					}
					logger.logSuccess('Deleted Successfully');
				} else if ($scope.isEdit == true) {
					var tmpDelList = [];
					for (var i = $scope.bookingData.routingData.length - 1; i >= 0; i--) {
						if ($scope.bookingData.routingData[i].selectRt == true) {
							tmpDelList.push($scope.bookingData.routingData[i]);
							$scope.bookingData.routingData.splice(i, 1);
						}
					}
					for (var i = 0; i < tmpDelList.length; i++) {
						if (tmpDelList[i].bookingRoutingId != null && tmpDelList[i].bookingRoutingId > 0) {
							$http.post($stateParams.tenantid + '/app/booking/deleteBkRouting', tmpDelList[i].bookingRoutingId).success(function(data) {
								if (data.success) {
									logger.logSuccess('Deleted Successfully');
								} else {
									logger.logError('Unable to delete');
								}
							})
						}
					}
				}
			})
		}
		///////////Delete ROW end//////////////////////////////////////



		$scope.checkdplicatesruchargedestFlag = function() {
			var farentheat = true;
			if ($scope.bookingData.boxData != null) {
				var len = $scope.bookingData.boxData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '6') {
						if ($scope.bookingData.boxData[i].temp != undefined &&
							$scope.bookingData.boxData[i].temp != null
							&& $scope.bookingData.boxData[i].temp != '') {
							if ($scope.bookingData.boxData[i].vent != undefined
								&& $scope.bookingData.boxData[i].vent != null
								&& $scope.bookingData.boxData[i].vent != '') {
								if ($scope.bookingData.boxData[i].humidity != undefined
									&& $scope.bookingData.boxData[i].humidity != null
									&& $scope.bookingData.boxData[i].humidity != '') {

								}
								else {
									farentheat = false;
									logger.logError('Please Select Humidity');

								}
							} else {
								farentheat = false;
								logger.logError('Please Select Vent');
							}
						} else {
							farentheat = false;
							logger.logError('Please Select Temperature(°C)');
						}
					}
				}




			}
			return farentheat;

		}

		//CHECK HAZ ---------------------------------

		$scope.checkdplicatesruchargedestFlaghaz = function() {
			var farentheathaz = true;
			if ($scope.bookingData.boxData != null) {
				var len = $scope.bookingData.boxData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.boxData[i].commodity == '4') {
						if ($scope.bookingData.boxData[i].hazardous != undefined &&
							$scope.bookingData.boxData[i].hazardous != null
							&& $scope.bookingData.boxData[i].hazardous != '') {
							if ($scope.bookingData.boxData[i].unCode != undefined
								&& $scope.bookingData.boxData[i].unCode != null
								&& $scope.bookingData.boxData[i].unCode != '') {
								if ($scope.bookingData.boxData[i].imcoCode != undefined
									&& $scope.bookingData.boxData[i].imcoCode != null
									&& $scope.bookingData.boxData[i].imcoCode != '') {

								}
								else {
									farentheathaz = false;
									logger.logError('Please Select IMCO Class');

								}
							} else {
								farentheathaz = false;
								logger.logError('Please Select UN Code');
							}
						} else {
							farentheathaz = false;
							logger.logError('Please Select Hazardous Cargo');
						}
					}
				}




			}
			return farentheathaz;

		}

		//CHECK HAZ END-----------------------------

		$scope.checkdplicatesruchargedestFlagReefer = function() {
			var farentheat = true;
			if ($scope.bookingData.boxData != null) {
				var len = $scope.bookingData.boxData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.boxData[i].commodity == '8' || $scope.bookingData.boxData[i].commodity == '6') {
						if (($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '8') || ($scope.bookingData.boxData[i].cntrType == 'R40H' && $scope.bookingData.boxData[i].commodity == '6')) {
						}
						else {
							farentheat = false;
							logger.logError('Container Type Should be R40H');
						}

					}
				}




			}
			return farentheat;

		}

		//					 var destFlag = $scope.checkdplicatesruchargedestFlag();
		//
		//					 if(destFlag)
		$scope.saveFinal = function() {
			if ($scope.saveCount == 0) {

				var rb = {
					bookingBean: $scope.bookingData
				}

				var destFlag = $scope.checkdplicatesruchargedestFlag();
				var reeferFlag = $scope.checkdplicatesruchargedestFlagReefer();
				var hazFlag = $scope.checkdplicatesruchargedestFlaghaz();

				if (destFlag) {
					if (reeferFlag) {
						if (hazFlag) {

							var rb = {
									bookingBean: $scope.bookingData
								}


								if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
									rb.bookingBean.pod = rb.bookingBean.fpod;
								}

								$http.post($stateParams.tenantid + '/app/booking/save', rb).success(function(data) {
									if (data.success == true) {
										$scope.saveCount++;
										logger.logSuccess('Booking Saved Successfully!!!')
										$scope.cancelsave();
										$scope.cancel();
									} else {
										if (data.message != null && data.message != '') {
											logger.logError(data.message);
											$scope.check = false;
										} else {
											logger.logError("Cannot be saved. Please try again");
											$scope.check = false;
										}
									}
								});
 
						}
					}
				}
			} else {
				logger.logError("Already saved!");
				$scope.check = false;
			}
		}


		 


		


		//////// draft //////////////////////////////////

		$scope.saveFinalDraft = function() {
			if ($scope.saveCount == 0) {

				var rb = {
					bookingBean: $scope.bookingData
				}

				var destFlag = $scope.checkdplicatesruchargedestFlag();
				var reeferFlag = $scope.checkdplicatesruchargedestFlagReefer();
				//var hazFlag = $scope.checkdplicatesruchargedestFlaghaz();


				if (destFlag) {
					if (reeferFlag) {
						//if (hazFlag) {

						var rb = {
								bookingBean: $scope.bookingData
							}

							if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
								rb.bookingBean.pod = rb.bookingBean.fpod;
							}

							$http.post($stateParams.tenantid + '/app/booking/saveDraft', rb).success(function(data) {
								if (data.success == true) {
									$scope.saveCount++;
									logger.logSuccess('Booking Saved Successfully!!!')
									$scope.cancelsave();
									$scope.cancel();
								} else {
									if (data.message != null && data.message != '') {
										logger.logError(data.message);
										$scope.check = false;
									} else {
										logger.logError("Cannot be saved. Please try again");
										$scope.check = false;
									}
								}
							});
							 
					}
				}
			} else {
				logger.logError("Already saved!");
				$scope.check = false;
			}
		}

		$scope.cancelsave = function() {
			ngDialog.close();


		}

		$scope.savewithoutHS = function() {
			ngDialog.close();


		}

 

		$scope.checkAdditionalCharges = function() {
			var surchargeQua = true;
			if ($scope.bookingData.addchargeData != null) {
				var len = $scope.bookingData.addchargeData.length;
				for (var i = 0; i < len; i++) {
					if ($scope.bookingData.addchargeData[i].addchrgcurrency != undefined &&
						$scope.bookingData.addchargeData[i].addchrgcurrency != null
						&& $scope.bookingData.addchargeData[i].addchrgcurrency != '') {
						if ($scope.bookingData.addchargeData[i].bookingqty != undefined
							&& $scope.bookingData.addchargeData[i].bookingqty != null
							&& $scope.bookingData.addchargeData[i].bookingqty != ''
							&& $scope.bookingData.addchargeData[i].bookingqty >= 1) {

						}
						else {
							surchargeQua = false;
							logger.logError('Please Change the Invalid Quantity......!!!');
						}

						if ($scope.bookingData.addchargeData[i].bookingrate != undefined
							&& $scope.bookingData.addchargeData[i].bookingrate != null
							&& $scope.bookingData.addchargeData[i].bookingrate != '') {

						}
						else {
							surchargeQua = false;
							logger.logError('Please Select Rate');
						}
						/*  }
						  else{
							   surchargeQua = false;
						   logger.logError('Please Select Quantity'); 
						   }*/

					} else {
						surchargeQua = false;
						logger.logError('Please Select Currency');
					}

				}




			}
			return surchargeQua;

		}



		$scope.updateFinal = function(rb) {
			$scope.check = true;

			var destFlag = $scope.checkdplicatesruchargedestFlag();
			var reeferFlag = $scope.checkdplicatesruchargedestFlagReefer();
			var hazFlag = $scope.checkdplicatesruchargedestFlaghaz();

			if (destFlag) {
				if (reeferFlag) {
					if (hazFlag) {

						var additionFlag = $scope.checkAdditionalCharges();
						if (additionFlag) {

							if (rb.bookingBean.quotation == undefined) {
								rb.bookingBean.quotation = "";
							} if (rb.bookingBean.quotation == null) {
								rb.bookingBean.quotation = "";
							}
							
							var rb = {
									bookingBean: $scope.bookingData
								}

								if (rb.bookingBean.pod == null || rb.bookingBean.pod == "" || rb.bookingBean.pod == undefined) {
									rb.bookingBean.pod = rb.bookingBean.fpod;
								}
							
							if(rb.bookingBean.dfFlag=='Yes' && ($scope.bookingData.boxData[0].vgm==null || $scope.bookingData.boxData[0].vgm=='' || $scope.bookingData.boxData[0].vgm==undefined )){
								
								logger.logError("VGM Fields Mandatory for DF Flag")
								$scope.check = false;
							}else{
								$http.post($stateParams.tenantid + '/app/booking/update', rb).success(function(data) {
									if (data.success == true) {
										logger.logSuccess(data.message)
										$scope.cancel();
									} else {
										if (data.message != null && data.message != '') {
											logger.logError(data.message)
											$scope.check = false;
										} else {
											logger.logError("Cannot be saved. Please try again");
											$scope.check = false;
										}
									}
								});
							}
							
							
						}
					}
				}
			}
		}
		$scope.checkundefined = function(value) {
			var invalid = false;
			if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
				invalid = true;
			}
			return invalid;

		}

		$scope.changecolor = function(id) {
			$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "red");
		}

		$scope.changecolor = function(id) {
			$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "red");

		}
		$scope.clearcolor = function(id) {
			$('#' + id + ' .selectivityId').find('input').css(
				"border-color", "#e8dddd");

		}


		$scope.checkValidation = function() {

			var alertmsg = "<ui><h4 backgroundcolor=green>Please fill the required fields</h4>";
			var msg = "";

			if ($scope.checkundefined($scope.bookingData.quotation)) {
				msg = msg + "<li>Quotation :Field is required.</li>";
				$scope.changecolor('quotation');
			} else {
				$scope.clearcolor('quotation');
			}
			//if ($scope.bookingData.bookingType == '2' || $scope.bookingData.bookingType == '3' || $scope.bookingData.bookingType == '4' || $scope.bookingData.bookingType == '5') {
			if ($scope.bookingData.bookingType == '2' || $scope.bookingData.bookingType == '3' || $scope.bookingData.bookingType == '4' || $scope.bookingData.bookingType == '5' || $scope.bookingData.bookingType == '8' || $scope.bookingData.bookingType == '9') {
				if ($scope.checkundefined($scope.bookingData.pod)) {
					msg = msg + "<li>POT :Field is required.</li>";
					$scope.changecolor('bookingType');
				} else {
					$scope.clearcolor('bookingType');
				}
			}
 

			angular.forEach($scope.bookingData.boxData, function(chargesDetail, index) {
				//					        
				if ($scope.checkundefined(chargesDetail.commodity)) {
					msg = msg + "<li>Row :" + (index + 1) + "# Commodity :Field is required.</li>";
					$scope.changecolor('commodity' + index);
				} else {
					$scope.clearcolor('commodity' + index);
				}

			});
			alertmsg = alertmsg + msg + "</ui>";
			if ($scope.checkundefined(msg)) {
				return '';
			} else {
				return alertmsg;
			}

		}
 


		$scope.updateQuote = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateQuote', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};


		//Anbu

		$scope.updateBookingType = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateBookingType', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};



		$scope.updateTempFinal = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateTemp', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};



		$scope.updateBookAddCharge = function(bookingForm) {
			var msg = $scope.checkValidation();
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {


				var rb = {
					bookingBean: $scope.bookingData
				}


				$http.post($stateParams.tenantid + '/app/booking/updateBookAddCharge', rb).success(function(result) {
					if (result.success) {
						logger.logSuccess("Update Successfully!");
						$state.go("app.documentation.booking.list", { tenantid: $stateParams.tenantid });
					} else {
						logger.logError(result.message);
					}
				});

			}

		};






		$scope.updateTemp = function(bookingForm) {
			if ($scope.isEdit == false) {
				var msg = $scope.checkValidation();
			}
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				if (new validationService().checkFormValidity(bookingForm)) {

					if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
						var rb = {
							bookingBean: $scope.bookingData
						}

						$http.post($stateParams.tenantid + '/app/booking/CheckbookBlCount?bookingNo=' + rb.bookingBean.bookingNo).success(function(data) {
							if (data.checksi > 0) {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  The Temp,Vent and Humidity details will be updated to SI and BL.Are you sure you want to update?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.updateTempFinal(rb);
								})
							} else {
								$scope.updateTempFinal(rb);
							}

						});



					} else {
						logger.logError('Please provide container detail');
					}
				} else {
					toaster.pop('error',
						"Please fill the required fields",
						logger
							.getErrorHtmlNew($scope.bookingForm.$validationSummary),
						5000, 'trustedHtml');
				}
			}
		}



		//Anbu change
		$scope.saveCopyBooking = function(bookingForm) {
			

			
			if (new validationService().checkFormValidity(bookingForm)) {

			if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
					var rb = {
						bookingBean: $scope.bookingData
					}

					var count = 0;
					var fpod = rb.bookingBean.fpod.substring(0, 5);
					
					
					
					
						if ($scope.bookingData.quotation == '') {
							ngDialog.openConfirm({
								template:

									' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

									'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
								plain: true,
								scope: $scope
							}).then(function(value) {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.saveFinal(rb);
									})
								}
								else {
									$scope.saveFinal(rb);
								}
							})
						} 

						else if ($scope.bookingData.etdsailDate) {


							ngDialog.openConfirm({
								template:

									' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Please confirm Vessel Timing has been updated.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

									'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
								plain: true,
								scope: $scope
							}).then(function(value) {

								$scope.saveFinal(rb);
							})

						}
						else {

							if (count > 0 && !rb.bookingBean.hsCode) {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.saveFinal(rb);
								})
							}
							else {
								$scope.saveFinal(rb);
							}
						}

					
					
					
					} else {
					toaster.pop('error',
					"Please fill the required fields",
					logger.getErrorHtmlNew($scope.bookingForm.$validationSummary),
					5000, 'trustedHtml');
			}
			}
			
			
			
		}
		



      //

		$scope.saveBooking = function(bookingForm) {
			if ($scope.isEdit == false) {
				var msg = $scope.checkValidation();
			}
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				if (new validationService().checkFormValidity(bookingForm)) {

					if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
						var rb = {
							bookingBean: $scope.bookingData
						}

						var count = 0;


						var fpod = rb.bookingBean.fpod.substring(0, 5);
 
						if ($scope.isEdit) {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> No shipments will be accepted without HS Code. </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Update</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.updateFinal(rb);
										})
									}
									else {
										$scope.updateFinal(rb);
									}


								})
							} else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.updateFinal(rb);
									})
								}
								else {
									$scope.updateFinal(rb);
								}
							}
						} else {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.saveFinal(rb);
										})
									}
									else {
										$scope.saveFinal(rb);
									}
								})
							}  

							else if ($scope.bookingData.etdsailDate) {


								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Please confirm Vessel Timing has been updated.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.saveFinal(rb);
								})

							}
							else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.saveFinal(rb);
									})
								}
								else {
									$scope.saveFinal(rb);
								}
							}

						}

					} else {
						logger.logError('Please provide container detail');
					}
				} else {
					toaster.pop('error',
						"Please fill the required fields",
						logger
							.getErrorHtmlNew($scope.bookingForm.$validationSummary),
						5000, 'trustedHtml');
				}
			}
		}
		$scope.from = $location.search().from;

		$scope.cancel = function() {
			if ($scope.from == 'conTrack') {
				$state.go('app.cim.containerBank.containerBankList');
			} else {
				$state.go('app.documentation.booking.list', {
					tenantid: $stateParams.tenantid
				});
			}

		}







		$scope.saveBookingDraft = function(bookingForm) {
			if ($scope.isEdit == false) {
				var msg = $scope.checkValidation();
			}
			if (!$scope.checkundefined(msg)) {
				logger.logError(msg);
			} else {
				if (new validationService().checkFormValidity(bookingForm)) {

					if ($scope.bookingData.boxData != null && $scope.bookingData.boxData.length > 0) {
						var rb = {
							bookingBean: $scope.bookingData
						}

						var count = 0;


						var fpod = rb.bookingBean.fpod.substring(0, 5);
/*
						if (fpod == 'AEJEA' || fpod == 'DJJIB' || fpod == 'BHBAH') {
							count = 1;
						}*/


						if ($scope.isEdit) {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> No shipments will be accepted without HS Code. </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Update</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.updateFinal(rb);
										})
									}
									else {
										$scope.updateFinal(rb);
									}


								})
							} else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.updateFinal(rb);
									})
								}
								else {
									$scope.updateFinal(rb);
								}
							}
						} else {
							if ($scope.bookingData.quotation == '') {
								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to continue without Quote?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									if (count > 0 && !rb.bookingBean.hsCode) {
										ngDialog.openConfirm({
											template:

												' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

												'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
											plain: true,
											scope: $scope
										}).then(function(value) {

											$scope.saveFinalDraft(rb);
										})
									}
									else {
										$scope.saveFinalDraft(rb);
									}
								})
							} 
							else if ($scope.bookingData.etdsailDate) {


								ngDialog.openConfirm({
									template:

										' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Please confirm Vessel Timing has been updated.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

										'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
									plain: true,
									scope: $scope
								}).then(function(value) {

									$scope.saveFinalDraft(rb);
								})

							}
							else {

								if (count > 0 && !rb.bookingBean.hsCode) {
									ngDialog.openConfirm({
										template:

											' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  No shipments will be accepted without HS Code.   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

											'    <button class="btn btn-info" type="button" ng-click="confirm()">Save</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>' + '  </div>',
										plain: true,
										scope: $scope
									}).then(function(value) {

										$scope.saveFinalDraft(rb);
									})
								}
								else {
									$scope.saveFinalDraft(rb);
								}
							}

						}

					} else {
						logger.logError('Please provide container detail');
					}
				} else {
					toaster.pop('error',
						"Please fill the required fields",
						logger
							.getErrorHtmlNew($scope.bookingForm.$validationSummary),
						5000, 'trustedHtml');
				}
			}
		}


		$scope.checkBookingCRO = function() {

			$scope.quotation = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				commodity: '',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				conNumber: '',
				containerreleaseCode: '',
				quotationDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}









			var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getCRO', bookingNo).success(function(datas) {
				$scope.quotation = datas.seaQuotationBean;
				$scope.quotation.bookingNo = datas.seaQuotationBean.bookingNo;
				$scope.quotation.quotationDtl = datas.lQuotationBean;
				$scope.quotation.sealDtl = datas.sealdtl;
			});
 
		}


		$scope.checkBookingGateDO = function(DOnum) {
			$scope.checkBookingGateOutDO(DOnum);
		}

		$scope.checkBookingGateOutDO = function(DOnum) {

			$scope.quotation = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				type: 'Export',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				quotationDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}


			//						var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getGateOutDO', $scope.deliveryOrderNum).success(function(datas) {
				$scope.conNoList = datas.getcontainer;
				$scope.quotation = datas.seaQuotationBean;
				$scope.quotation.quotationDtl = datas.lQuotationBean;
			}).error(function(datas) {

			});


		}
		$scope.checkBookingGateInDO = function(Donum) {


			var bookingNo = $location.search().bookingNo;

			$http.post($stateParams.tenantid + '/app/booking/getGateInDO', $scope.deliveryOrderNum).success(function(result) {

				$scope.isEdit = true;
				$scope.gateIn = result;
				if ($scope.gateIn) {

				}
				if (result.isEdit == false) {
					logger
						.logError("Please Try Again");
				} else {

				}
			}).error(function(data) {
			});


		}
		$scope.checkBookingGate = function() {
			$scope.checkBookingGateOut();
		}
		
		
		
		// GATE OUT -----------------

		$scope.checkBookingGateOut = function() {

			$scope.quotation = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				type: 'Export',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				gateOutNo: '',
				quotationDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '', gateoutno: '', croNo: '', depot: '', offhire: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}


			var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getGateOut', bookingNo).success(function(datas) {
				$scope.conNoList = datas.getcontainer;
				$scope.quotation = datas.seaQuotationBean;
				$scope.quotation.quotationDtl = datas.lQuotationBean;
			}).error(function(datas) {

			});


		}



		//--------------------- END -------------
		// GATE IN -----------------
		$scope.checkBookingGateIn = function() {


			var bookingNo = $location.search().bookingNo;

			$http.post($stateParams.tenantid + '/app/booking/getGateIn', bookingNo).success(function(result) {

				$scope.isEdit = true;
				$scope.gateIn = result;
				console.log("GateIN tab details",$scope.gateIn);
				if ($scope.gateIn) {

				}
				if (result.isEdit == false) {
					logger
						.logError("Please Try Again");
				} else {

				}
			}).error(function(data) {
			});


		}

		//--------------------- END -------------	
		
		
		///ICD START
		
$scope.ICDTypeFlag=false;

$http.post($stateParams.tenantid + '/app/booking/getbookType?bookingNo=', bookingNo).success(function(datas) {
	
	if(datas.bookPortType=="ICD"){
		$scope.ICDTypeFlag=true;
	}else{
		$scope.ICDTypeFlag=false;
	}
	
});
		$scope.checkIcdGate = function() {
		$scope.checkIcdGateOut();
		}
		
		
		
		//ICD GATE OUT -----------------

		$scope.checkIcdGateOut = function() {

			$scope.icdBooking = {
				service: '',
				aol: '',
				origin: '',
				customer: '',
				salesPerson: '',
				vendor: '',
				attention: '',
				quotationDate: '',
				branch: '',
				aod: '',
				destination: '',
				shipper: '',
				salesType: '',
				carrier: '',
				termConditions: '',
				mode: '1',
				currency: '',
				term: '',
				type: 'ICD Export Gate Out',
				consignee: '',
				nominatedBy: '',
				validityDate: '',
				remarks: '',
				vessel: '',
				dimensionName: '',
				gateOutNo: '',
				icdBookingDtl: [{ id: 0, conType: '', quantity: '', depot: '', allocDate: '', gateoutno: '', croNo: '', depot: '' }],
				sealDtl: [{ id: 0, sealNo: '', sealFrom: '', sealTo: '', count: '' }]

			}


			var bookingNo = $location.search().bookingNo;
			$http.post($stateParams.tenantid + '/app/booking/getIcdGateOut', bookingNo).success(function(datas) {
				$scope.conNoList = datas.getcontainerIcd;
				$scope.icdBooking = datas.seaQuotationBeanIcd;
				$scope.icdBooking.icdBookingDtl = datas.lQuotationBeanIcd;
			}).error(function(datas) {

			});


		}
		
		
		
		// GATE IN -----------------
		$scope.checkIcdGateIn = function() {


			var bookingNo = $location.search().bookingNo;

			$http.post($stateParams.tenantid + '/app/booking/getIcdGateIn', bookingNo).success(function(result) {

				$scope.isEdit = true;
				$scope.gateInIcd = result;
				console.log("GateIN tab details",$scope.gateIn);
				if ($scope.gateIn) {

				}
				if (result.isEdit == false) {
					logger
						.logError("Please Try Again");
				} else {

				}
			}).error(function(data) {
			});


		}
		
		/***------------END-----------****/
		
		
		
		
		
		
		

		$scope.checkBookingShippingInstruction = function() {
			//////////////////////////////////////////////////

			$scope.blNoData = {
				blNo: '',
				bookingNo: '',
				issuePlace: '',
				issueDate: '',
				onBoard: '',
				vslVoyage: '',
				receiptAt: '',
				pol: '',
				pod: '',
				pot: '',
				fpod: '',
				pod1: '',
				disPol: '',
				disPod: '',
				disFpod: '',
				disvessel: '',
				disvoyage: '',
				disPor: '',
				terms: '',
				noBls: 3,
				ref: '',
				mVoyage: '',
				loadType: '',
				service: '',
				client: '',
				jobNo: '',
				agent: '',
				remarks: '',
				shipment: '',
				status: '',
				released: '',
				messers: '',
				shippers: '',
				cnee: '',
				notify1: '',
				notify2: '',
				forwarder: '',
				shipperId: '',
				cneeId: '',
				notify1Id: '',
				notify2Id: '',
				forwarderId: '',
				mainCom: '',
				twgt: '',
				gwgt: '',
				nwgt: '',
				cbm: '',
				pkgs: '',
				goods: '',
				marks: '',
				imcoCharge: '',
				unCode: '',
				deliveryAgent: '',
				polSeq: '',
				podSeq: '',
				soc: false,
				detentionTariffType: '',
				addContainerStatus: true,
				blcntrDtlList: [
					{
						chargeList: []
					}
				],
				blpckDtlList: [{
					packageList: []
				}],
				blCharges: [],
				removeCntr: [],
				removeCntrCharge: [],
				removeCntrPckg: [],
				removeCharge: []

			};
			$scope.blNoData.blcntrDtlList = [];
			var bookingNo = $location.search().bookingNo;

			//							$http.post($stateParams.tenantid+ '/app/booking/getGateIn', bookingNo).success(function(result) {


			$http.post($stateParams.tenantid + '/app/booking/getShipMentOrder', bookingNo).success(function(result) {

				var data = [{ id: result.bookingNo, text: result.bookingNo }];
				$scope.bookingList = data;
				$scope.blNoData = result;



				$scope.isEdit = true;
				if ($scope.isEdit) {
					$http.post($stateParams.tenantid + '/api/shipmentorder/getContainerListdrop', $scope.blNoData).success(function(datas) {
						$scope.containerList = datas;
					});
				}
				else {
					$http.post($stateParams.tenantid + '/api/shipmentorder/getContainerListdrop', $scope.blNoData).success(function(datas) {
						$scope.containerList = datas;
					});
				}

			}).error(function(data) {
			});

		};

		$scope.checkOnBoard = function(voyage) {

			var onBoardNo = $stateParams.onBoardNo;
			$scope.id = $stateParams.onBoardNo;
			$scope.onBoard = {
				vessel: '',
				voyage: '',
				port: '',
				service: '',
				onBoardDate: '',
				slotOperator: '',
				containerDtl: [],
				count: []

			}

			$scope.slotList = [];
			$http.post($stateParams.tenantid + '/app/booking/getOnBoardDetails', voyage).success(function(data) {

				//					    $http.post($stateParams.tenantid+'/app/onBoard/getOnBoardDetails', onBoardNo).success(function(data) {
				$scope.onBoard.containerDtl = data.detailList
				$scope.onBoard.vessel = data.detailList[0].vessel;
				$scope.onBoard.voyage = data.detailList[0].voyage;
				$scope.onBoard.port = data.detailList[0].port;
				$scope.onBoard.onBoardDate = data.detailList[0].onBoardDate;
				$scope.onBoard.count = data.contList;
				$scope.portfromonboard = data.detailList[0].port;

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});






		}

		$scope.checkDischarge = function(voyage, port) {



			$scope.discharge = {
				vessel: '',
				voyage: '',
				port: '',
				terminal: '',
				arrivalDate: '',
				dischargeDate: '',
				detailDate: '',
				detailList: [],


			};

			$scope.detailList = {
				bookingNum: '',
				blNumber: '',
				customerName: '',
				containerNumber: '',
				containerType: '',
				isTransit: '',
				dischargeStatusDate: '',
				select1: false,
				disabled: false
			}







			$scope.isEdit = true;
			//						 $http.post($stateParams.tenantid+'/app/booking/getOnBoardDetails',voyage).success(function(data) {
			var bookingNo = $location.search().bookingNo;
			var fpod = $location.search().fpod;

			// $http.get($stateParams.tenantid+'/app/booking/discharge?voyage=' +voyage+'&port='+port).success(function(result) {
			$http.get($stateParams.tenantid + '/app/booking/dischargeFpod?bookingNo=' + bookingNo + '&fpod=' + fpod).success(function(result) {

				//	$http.post($stateParams.tenantid+ '/app/booking/dischargeNew',bookingNo).success(function(datas) {

				if (result.isEdit == false) {
					logger.logError("Please Try Again");
				} else {
					$scope.discharge = result;
					$scope.rowCollection = result.detailList;
					$scope.rowCollectionView = result.detailListforView;
				}

			}).error(function(data) {

			});


		}

		$scope.checkdeliveryOrder = function(blNumber) {


			var onBoardNo = $stateParams.onBoardNo;
			$scope.id = $stateParams.onBoardNo;
			$scope.onBoard = {
				vessel: '',
				voyage: '',
				port: '',
				service: '',
				onBoardDate: '',
				slotOperator: '',
				containerDtl: [],
				count: []

			}
             var bookingNo = $location.search().bookingNo;
			$scope.slotList = [];
			$http.post($stateParams.tenantid + '/app/booking/deiveryorder', bookingNo).success(function(result) {

				if (result.success == false) {
					logger.logError("Please Try Again");
				} else {

					$scope.deliveryorder = result;
					$scope.deliveryOrderNum = result.doNumber;

					if (result.doimport == "true") {
						$scope.deliveryorder.doimport = true;
					} else {
						$scope.deliveryorder.doimport = false;
					}

					if (result.reexport == "true") {
						$scope.deliveryorder.reexport = true;
					} else {
						$scope.deliveryorder.reexport = false;
					}

					if (result.transit == "true") {
						$scope.deliveryorder.transit = true;
					} else {
						$scope.deliveryorder.transit = false;
					}

					if (result.tempadmission == "true") {
						$scope.deliveryorder.tempadmission = true;
					} else {
						$scope.deliveryorder.tempadmission = false;
					}

					if (result.dfsa == "true") {
						$scope.deliveryorder.dfsa = true;
					} else {
						$scope.deliveryorder.dfsa = false;
					}

					if (result.fz == "true") {
						$scope.deliveryorder.fz = true;
					} else {
						$scope.deliveryorder.fz = false;
					}


					if (result.cdrcash == "true") {
						$scope.deliveryorder.cdrcash = true;
					} else {
						$scope.deliveryorder.cdrcash = false;
					}

					if (result.cdr == "true") {
						$scope.deliveryorder.cdr = true;
					} else {
						$scope.deliveryorder.cdr = false;
					}


					if (result.deposit == "true") {
						$scope.deliveryorder.deposit = true;
					} else {
						$scope.deliveryorder.deposit = false;
					}

					if (result.credit == "true") {
						$scope.deliveryorder.credit = true;
					} else {
						$scope.deliveryorder.credit = false;
					}

					if (result.stang == "true") {
						$scope.deliveryorder.stang = true;
					} else {
						$scope.deliveryorder.stang = false;
					}

					if (result.bankg == "true") {
						$scope.deliveryorder.bankg = true;
					} else {
						$scope.deliveryorder.bankg = false;
					}


					if (result.other == "true") {
						$scope.deliveryorder.other = true;
					} else {
						$scope.deliveryorder.other = false;
					}

					if (result.fit == "true") {
						$scope.deliveryorder.fit = true;
					} else {
						$scope.deliveryorder.fit = false;
					}


				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		}






		$scope.checkBookingBL = function() {


			$scope.rowCollectionFollowup = [];
			$scope.referralList = [];
			$scope.isEdit = false;

			$scope.tairDetailList = [];

			$scope.blNoData = {
				blNo: '',
				jobNo: '',
				issuePlace: '',
				issueDate: '',
				onBoard: '',
				vslVoyage: '',
				receiptAt: '',
				pol: '',
				pod: '',
				pot: '',
				fpod: '',
				disPol: '',
				disPod: '',
				disFpod: '',
				disvessel: '',
				disvoyage: '',
				disPor: '',
				terms: '',
				noBls: 3,
				ref: '',
				mVoyage: '',
				loadType: '',
				service: '',
				client: '',
				jobNo: '',
				agent: '',
				remarks: '',
				shipment: '',
				payer: '',
				status: '',
				released: '',
				messers: '',
				shippers: '',
				deliveryAgent: '',
				polSeq: '',
				podSeq: '',
				cnee: '',
				notify1: '',
				notify2: '',
				forwarder: '',
				maincom: 'SHIPPERS LOAD STOW AND COUNT',
				twgt: '',
				gwgt: '',
				nwgt: '',
				cbm: '',
				pkgs: '',
				goods: '',
				marks: '',
				shipperId: '',
				cneeId: '',
				notify1Id: '',
				notify2Id: '',
				forwarderId: '',
				unCode: '',
				imcoCharge: '',
				otherblno: '',
				blrelease: false,
				rfs: false,
				soc: false,
				multimodel: false,
				detentionTariff: true,
				printstatus: false,
				sailingstatus: false,
				checkNetWgt: false,
				blreleaseremeraks: '',
				count: '',
				rob: false,
				robVessel: '',
				robVoyage: '',
				robFpod: '',
				robPol: '',
				detentionTariffType: '',
				blcntrDtlrobPolrobPolList: [
					{
						chargeList: []
					}
				],
				blpckDtlList: [{
					packageList: []
				}],
				blCharges: [],
				removeCntr: [],
				removeCntrCharge: [],
				removeCntrPckg: [],
				removeCharge: []

			};
			$scope.blNoData.removeCntr = [];
			$scope.blNoData.removeCntrCharge = [];
			$scope.blNoData.removeCntrPckg = [];














			$scope.termsOfPayment = [
				{ id: '1', text: 'Collect' },
				{ id: '2', text: 'Prepaid' },
				{ id: '3', text: 'Third Party Collect' },
			];
			$scope.load = [
				{ id: 'FCL', text: 'FCL' },
				{ id: 'LCL', text: 'LCL' },
			];

			$scope.jobno = [
				{ id: '', text: '---select---' },
				{ id: 'J001', text: 'J001' },
				{ id: 'J002', text: 'J002' },
				{ id: 'J003', text: 'J003' },
			];

			$scope.statusList = [
				{ id: 'Hold', text: 'Hold' },
			];








			$scope.jobList = [];

			$scope.isEdit = true;
			//				     	  $http.get($stateParams.tenantid+ '/api/outWard/getCustomereditDropdown?blNo=' +blNo).success(function(data1) {
			//				     			$scope.customerList1 = data1;
			//
			//				     		});
			var bookingNo = $location.search().bookingNo;
			$http.get($stateParams.tenantid + '/api/outWard/getBL?bookingNo=' + bookingNo).success(function(result) {
				if (result.blNo == null || result.blNo == "") {
					logger.logError("BL not Allocated for your Booking No..!!");

				}
				$scope.BLnumber = result.blNo;
				$scope.voyage = result.vslVoyage;
				$scope.isEdit = true;
				if (result.goods != null && result.goods != '') {
					var text5 = result.goods;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.goods = text5;
				}
				if (result.shipper != null && result.shipper != '') {
					var text5 = result.shipper;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.shipper = text5;
				}
				if (result.cnee != null && result.cnee != '') {
					var text5 = result.cnee;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.cnee = text5;
				}
				if (result.notify1 != null && result.notify1 != '') {
					var text5 = result.notify1;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.notify1 = text5;
				}
				if (result.notify2 != null && result.notify2 != '') {
					var text5 = result.notify2;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.notify2 = text5;
				}
				if (result.forwarder != null && result.forwarder != '') {
					var text5 = result.forwarder;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.forwarder = text5;
				}
				if (result.marks != null && result.marks != '') {
					var text5 = result.marks;
					text5 = text5.replace(/\r?<br>/g, '\n');
					result.marks = text5;
				}
				$scope.blNoData.count = result.count;
				$scope.bltype = result.bltype;
				// alert("1 :"+result.printstatus +" 2:"+result.sailingstatus);
				if (result.userId != 'E0019' && result.userId != 'E0021' && result.userId != 'E0001') {
					if (result.printstatus == true) {
						$scope.isPrintLimitExceed = true;
						logger.logError("NOTE: BL print count limit exceeded. Data cannot be modified..!!");
					} else if (result.sailingstatus == true) {
						$scope.sailing = true;
						logger.logError("NOTE: Date Range Exceeded From Vessel Sailing..!!");
					}
				}
				$scope.jobList = [{ id: result.jobNo, text: result.jobNo }];
				if (result.terms == "1") {
					$scope.blNoData.terms = 'Collect';
				} else if (result.terms == "2") {
					$scope.blNoData.terms = 'Prepaid';
				} else if (result.terms == "3") {
					$scope.blNoData.terms = 'Third Party Collect';
				}
				$scope.blNoData = result;
				for (var i = 0; i < $scope.blNoData.blcntrDtlList.length; i++) {
					$scope.blNoData.blcntrDtlList[i].cntrNo = result.blcntrDtlList[i].containernumber.toString();
					$scope.blNoData.blcntrDtlList[i].type = result.blcntrDtlList[i].conType.toString();
				}

			}).error(function(data) {
			});

		}
		$scope.checkBookingFreightInv = function() {


			$scope.pendingBlList = [];
			$scope.invoiceData = {
				invoiceNo: '',
				blNo: '',
				billDate: '',
				customer: '',
				customerName: '',
				agent: '',
				agentName: '',
				vessel: '',
				vesselName: '',
				voyage: '',
				voyageName: '',
				bookingNo: '',
				total: 0,
				grandTotal: 0,
				quotation: '',
				exchangeRate: 1.0,
				currency: '',
				chargesDetails: [],
				detailList: []
			}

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
			var today = dd + '/' + mm + '/' + yyyy;
			//					$scope.invoiceData.billDate = today;

			//				    $http.get($stateParams.tenantid+'/app/invoice/pendingBlList').success(function(response) {
			//				        $scope.pendingBlList = response.list;
			//				    });

			var invoiceNo = $scope.BLnumber;

			if (invoiceNo != null && invoiceNo != undefined && invoiceNo != '') {
				//						  $http.post($stateParams.tenantid+ '/app/invoice/viewDetails',invoiceNo).success(function(data) {
				$http.post($stateParams.tenantid + '/app/booking/getfreightInv', invoiceNo).success(function(data) {

					if (data.success == true) {
						$scope.invoiceData = data.invoiceBean;
						$scope.invoiceData.chargesDetails = data.invoiceBean.detailList;
						//									$scope.invoiceData.billDate = today;
					} else {
						logger.logError("Invoice Not Allocated...");
					}
				});
			}
		}


		// Additional charges code

		


		$http.post($stateParams.tenantid + '/app/booking/getContainerType').success(function(data) {
 			$scope.conTypeList = data;
 		});

		$scope.uomList = [

			{ id: 'PER CTR', text: 'PER CTR' },
			{ id: 'PER DAY PER CTR', text: 'PER DAY PER CTR' },
			{ id: 'PER DAY PER MOVE', text: 'PER DAY PER MOVE' },
			{ id: 'PER CHASSIS', text: 'PER CHASSIS' },
			{ id: 'PER BL', text: 'PER BL' },
			{ id: 'PER DO', text: 'PER DO' }

		]

		$scope.contTypeList = [

			{ id: 'Freight', text: 'Freight' },
			{ id: 'Local', text: 'Origin' },
			{ id: 'LocalDest', text: 'Destination' }

		]

		$scope.addAdditionalRow = function() {
			var tempBoxData = {
				bookingDtlId: '',
				surcharge: '',
				chargeType: '',
				uom: '',
				conType: '',
				addchrgcurrency: '',
				addchrgtax: '',
				bookingrate: '',
				bookingqty: '',
				bookremarks: '',
				hazardous: false,
				flexi: false,
				isOog: false,
				grossWgt:''
			}
			$scope.bookingData.addchargeData.push(tempBoxData);
		}





		$scope.removeRow = function() {
			$scope.tablerow = [];
			for (var index = 0; index < 1; index++) {
				angular.forEach($scope.bookingData.addchargeData, function(row, index) {
					var check = row.select;

					if (check == undefined || check == "") {
						$scope.tablerow.push(row);
					} else if (index > 0) {
						$scope.bookingData.addchargeData = $scope.tablerow;

					}
				});
			}

		};

		$scope.cancelng = function() {
			ngDialog.close();
		}


		
		
		$scope.userLogHistory = function(){
	    	$http.get($stateParams.tenantid+'/api/outWard/getUserlogHistoryBooking?bookingNo=' + bookingNo).success(function(result) {
	         	$scope.rowCollection=result.userLogHistoryList;
	         	console.log("getUserlogHistory",$scope.rowCollection);
	         
	     }).error(function(data) {
	        console.log("data" + data);
	    });
	    }
		
		
		


	});




app.service("ListService", function($http, $q, $stateParams) {



	this.getMloList = function(pol) {
		var emptyList = $q.defer();


		$http.post($stateParams.tenantid + '/app/commonUtility/getMtyAvailable', pol).success(function(data) {
			emptyList.resolve(data);


		}).error(function(data) {

			emptyList.reject("Failed to get  List");

		});
		return emptyList.promise;
	}





	this.getDateInDDMMYYYY = function convert(str) {
		var date = new Date(str), mnth = ("0" + (date.getMonth() + 1)).slice(-2), day = ("0" + date.getDate()).slice(-2);
		return [day, mnth, date.getFullYear()].join("-");
	}
});
app.controller('quotationtableCtrl', function($scope, $http, $filter, logger, $stateParams) {/*
	 $scope.$watch('quotation.quotationDtl[trIndex].transactionType', function(newValue, oldValue) {
		 var id = newValue;
			$http.get($stateParams.tenantid+'/app/seaquotation/getServicePartnerListid?id='+ id).success(function(datas) {
				 $scope.serviceParnrDropList=datas.serviceParnrList;
			  
			}).error(function(data) {

			});
	  });
*/});

app.controller('icdBookingtableCtrl', function($scope, $http, $filter, logger, $stateParams) {/*
	 $scope.$watch('quotation.quotationDtl[trIndex].transactionType', function(newValue, oldValue) {
		 var id = newValue;
			$http.get($stateParams.tenantid+'/app/seaquotation/getServicePartnerListid?id='+ id).success(function(datas) {
				 $scope.serviceParnrDropList=datas.serviceParnrList;
			  
			}).error(function(data) {

			});
	  });
*/});

app.controller('routingtableCtrl', function($scope, $http, $filter, logger, $stateParams, $location) {
	$scope.tenant = $stateParams.tenantid;

	$scope.$watch('bookingData.routingData[trIndex1].vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.post($stateParams.tenantid + '/app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
				$scope.bookingData.routingData[$scope.trIndex1].rVoyageList = data;
			});
		}

	});



	$scope.$watchCollection('[bookingData.routingData[trIndex1].vessel,bookingData.routingData[trIndex1].voyage,bookingData.routingData[trIndex1].toPort]', function(newValue, oldValue) {
		if (newValue[0] != '' && newValue[0] != undefined && newValue[1] != '' && newValue[1] != undefined && newValue[2] != '' && newValue[2] != undefined) {

			var trindex = $scope.trIndex1;
			$http.post($stateParams.tenantid + '/app/booking/getEta?vessel=' + newValue[0] + '&voyage=' + newValue[1] + '&toPort=' + newValue[2]).success(function(data) {


				$scope.bookingData.routingData[trindex].eta = data.bookingBean.etadate;





			});
		}
	});

});

app.controller('bookingdtlPartCtrl', function($scope, $http, $filter, logger,$stateParams,ngDialog) {
	
	$scope.$watchCollection('[bookingData.boxData[trIndex].cntrType]',function(newValue, oldValue) {
		 var k=0;
			if($scope.bookingData.boxData[$scope.trIndex].cntrType != null){
			 
//			 for(var i=0; i < $scope.bookingData.boxData.length; i++){
//					if(i != $scope.trIndex){
//						if($scope.bookingData.boxData[i].cntrType != null &&  $scope.bookingData.boxData[i].cntrType != "" && $scope.bookingData.boxData[i].cntrType != undefined){
//							
//							if($scope.bookingData.boxData[i].cntrType ==  $scope.bookingData.boxData[$scope.trIndex].cntrType){
//								$scope.bookingData.boxData[$scope.trIndex].cntrType='';
// 								k++;
//							}
//						}
//					}
//				}
		 }
			
//			if(k > 0){
//				 logger.logError("Same container type not allowed to select!");
//			}
		});
	
	
	$scope.$watchCollection('[bookingData.quotation, bookingData.boxData[trIndex].cntrType]',function(newValue, oldValue) {
		//if ($scope.isEdit == true) {
			if(newValue[0] !=null && newValue[0] !='' && newValue[1] != null && newValue[1] != ''){
				
				$http.post($stateParams.tenantid + '/app/booking/getContypeforQuote?quotationNo=' + newValue[0] + '&conType=' + newValue[1]).success(function(data) {
					if(data.success != undefined){
					if (data.boxList.length > 0) {
						//$scope.bookingData.boxData[$scope.trIndex].noOfBox = data.boxList[0].noOfBox ; 
						$scope.bookingData.boxData[$scope.trIndex].commodity = data.boxList[0].commodity ; 
						$scope.bookingData.boxData[$scope.trIndex].polfreeDays = data.boxList[0].polfreeDays ; 
						$scope.bookingData.boxData[$scope.trIndex].freeDays = data.boxList[0].freeDays ; 
						$scope.bookingData.boxData[$scope.trIndex].hazardous = data.boxList[0].hazardous ; 
						$scope.bookingData.boxData[$scope.trIndex].isOog = data.boxList[0].isOog ; 
						$scope.bookingData.boxData[$scope.trIndex].unCode = data.boxList[0].unCode ;
						$scope.bookingData.boxData[$scope.trIndex].imcoCode = data.boxList[0].imcoCode ;

					} else {
 						logger.logError('The selected container type is not available in RRR & Quotation.!!! ');
 						$scope.bookingData.boxData[$scope.trIndex].cntrType ='';
 					}
					}
				});
 
		 }
		//}
 			 
		});
	
	
	

	


});




app.controller('conCFStableCtrl', function($scope, $http, $filter, logger,$stateParams,$rootScope) {
	 
	 $scope.$watch('consigneeUpdate.dpdWiseList[trIndex].pod', function(newValue, oldValue) {
			 if(newValue != "" && newValue != null){
				 $http.post($stateParams.tenantid+'/api/consignee/getpodList?Code='+newValue).success(function(result) {
					  $scope.terminalList=result.terminalList; 
	    	    })  
			 }
	  });
	 
	 $scope.$watch('consigneeUpdate.dpdWiseList[trIndex].cfsName', function(newValue, oldValue) {
			 if(newValue != "" && newValue != null){ 

				angular.forEach($scope.cfsList, function(row, index) {
				 var na= row.id;
					if (na == newValue) { 
						$scope.consigneeUpdate.dpdWiseList[$scope.trIndex].cfsCustomsCode = row.cfsCustomsCode;
						$scope.consigneeUpdate.dpdWiseList[$scope.trIndex].cfsTerminalCode = row.terminalCode;
					    $rootScope.freezeCFS =true;
						} else{
							$rootScope.freezeCFS =false;
						} 
			});
				
		 
		 }
 });
	 
});




app.controller('conICEtableCtrl', function($scope, $http, $filter, logger,$stateParams,$rootScope) {
	
    
    $scope.gstHandle = function(row) {	
    	
    	if($scope.edit){
    	
    	//$scope.fixedValue="";
      //if(row.gstNo !=null && row.gstNo !=''&& row.gstNo!=undefined){
    	 
    	   if ( row.gstNo.length>=12 ){
    	   $scope.fixedValue=row.gstNo.slice(0, 12);
    	   }
     
       if ( row.gstNo.length<=12 )
       {
          event.preventDefault();
          row.gstNo = $scope.fixedValue;
       }
    //}
    	}
    }
	
 	
	 $scope.$watch('consigneeUpdate.iceWiseList[trIndex].state', function(newValue, oldValue) {
 			 if(newValue != "" && newValue != null){
  				angular.forEach($scope.stateList, function(row, index) {
					 var na= row.id;
						if (na == newValue) { 
							$scope.consigneeUpdate.iceWiseList[$scope.trIndex].stateGstCode = row.stateGstCode;
							$scope.consigneeUpdate.iceWiseList[$scope.trIndex].gstNo =row.stateGstCode+ $scope.consigneeUpdate.consigpanno;
							$rootScope.freezeICE =true;
						}  else{
							$rootScope.freezeCFS =false;
						} 
				});
  				
			 }
	  });
	 
	 $scope.$watch('[consigneeUpdate.iceWiseList[trIndex].pinCode,consigneeUpdate.iceWiseList[trIndex].state]', function(newValue, oldValue) {
		 if(newValue != "" && newValue != null){
			
			    var val = newValue[0].length;
			    var pinCode =  newValue[0] ;
		    var state =  newValue[1] ;

			 if ($scope.consigneeUpdate.iceWiseList[$scope.trIndex].state != null && $scope.consigneeUpdate.iceWiseList[$scope.trIndex].state != undefined &&$scope.consigneeUpdate.iceWiseList[$scope.trIndex].state != "" )
			 {
	     if (val == 6){

	      $http.post($stateParams.tenantid+'/api/consignee/checkPinRange?pinCode='+pinCode+ '&state='+state).success(function(result) {
				  if (result.success == false)
				  {
				  logger.logError(result.message);
				}
	 	    })  
	         	}
	       }
			 
				
		 }
	});
});
  


