<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li{background-color:#3B8A8A;}
.textareath{resize:vertical;max-height:124px;}
/* tbody {max-height: 200px;overflow: auto;}
thead,tbody {display: block;} */
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
  <tabset justified="true" class="tab-container">
    <tab heading="{{tabs[0].title}}" >
      <div class="panel-body">
    	<form class="form-horizontal" name="LeadMasterForm" novalidate method="POST">
		    <div class="row">
		     <div class="col-sm-12 col-md-12 col-lg-6">
		      <fieldset>
		        <div class="form-group">
		        <label class="col-md-4 control-label">Tel Number
		         <span style="color: red;">*</span>
		         </label>
		        <div class="col-md-5">
		         <input type="text" class="form-control input-sm" name="teleNumber"  
		         ng-model="LeadMasterData.telexNum" validation="required" friendly-name="Tel Number">
		        </div>
		       </div>
		        <div class="form-group" ng-if="LeadMasterEditData.conIdEdit" style="display:none;">
		          <label class="col-md-4 control-label">Lead ID<span style="color: red;"></span></label>
		          <div class="col-md-5">
		           <label class="col-md-6 control-label" ng-if="LeadMasterEditData.isEdit">{{LeadMasterData.leadId}}</label>
		          </div>
		         </div>
			       <div class="form-group">
			        <label class="col-md-4 control-label">
			         Lead Name
			          <span style="color: red;">*</span>
			        </label>
			        <div class="col-md-5">
			         <!-- <input type="text" class="form-control input-sm" name="leadName" ng-model="LeadMasterData.leadName" id="leadName" 
			         message-id="leadName" validator="required"   valid-method="submit" > -->
			         
			         <input type="text" class="form-control input-sm" id="txtleadName" name="Lead Name"  ng-model="LeadMasterData.leadName" 
						validation="required" friendly-name="Lead Name" form-name="LeadMasterForm"
						typeahead="ac.leadName as ac.leadName for ac in leadNameList| filter:$viewValue |limitTo:10 | concatLeadName: $viewValue"  
						typeahead-min-length='1' typeahead-input-formatter="fetchSelectedLeadName($model,LeadMasterData)"/>
			        </div>
			       </div>
		 			<div class="form-group">
		           <label  class="control-label col-md-4">Address
		            </label>
		           <div class="col-md-5">
		            <textarea ng-model="LeadMasterData.address" id="address" name="address" class="custom-scroll width_100 textareath" rows="2" >
		            </textarea>
		           </div>
		          </div>
		          <div class="form-group">
			        <label class="col-md-4 control-label">City
			          </label>
			        <div class="col-md-5">
			         <selectivity list="portList" property="LeadMasterData.city" id="city_id"></selectivity>
			        </div>
			       </div>
		        
			        <div class="form-group">
				        <label class="col-md-4 control-label">
				         Country Name
				         </label>
				        <div class="col-md-5">
				        <selectivity list="countryList" property="LeadMasterData.countryName" 
				        id="country_id"></selectivity>
				        </div>
			       	</div>
		
		
			         <div class="form-group">
				        <label class="col-md-4 control-label">
				         Currency
				         </label>
				        <div class="col-md-5">
				 		<selectivity list="currencyList" property="LeadMasterData.currency" 
				 		id="currency_id" ></selectivity>
				        </div>
				     </div>
		      </fieldset>
		     </div>
		
		
		     <div class="col-sm-12 col-md-12 col-lg-6">
		      <fieldset>
		      <div class="form-group">
		        <label class="col-md-4 control-label"> Email <span style="color: red;">*</span>
		        </label>
		        <div class="col-md-5">
		         <input type="text" class="form-control input-sm" name="email"
		         ng-model="LeadMasterData.email" validation="required" friendly-name="Email" />
		        </div>
		       </div>
		       <div class="form-group">
		        <label class="col-md-4 control-label">Lead Short Name
		        <span style="color: red;">*</span>
		        </label>
		        <div class="col-md-5">
		          <input type="text" class="form-control input-sm" 
		          ng-model="LeadMasterData.leadShortName" name="shortName" id="shortName" form-name="LeadMasterForm" 
		          typeahead="r.id as r.id for r in leadShortNameList| filter:$viewValue |limitTo:10"  
		          typeahead-min-length='1' validation="required" friendly-name="Lead Short Name" />
		        </div>
		       </div>
		
		         <div class="form-group">
		        <label class="col-md-4 control-label">Address1</label>
		        <div class="col-md-5">
		         <textarea ng-model="LeadMasterData.address1" name="address1" 
		         class="custom-scroll width_100 textareath" rows="2"  >
		            </textarea>
		        </div>
		       </div>
		       
		       <div class="form-group">
		        <label class="col-md-4 control-label">
		         Area
		        </label>
		        <div class="col-md-5">
		         <input type="text" class="form-control input-sm" name="area" id="area"  ng-model="LeadMasterData.area" />
		        </div>
		       </div>
		      
		       <div class="form-group">
		        <label class="col-md-4 control-label">
		         Fax No
		        </label>
		        <div class="col-md-5">
		         <input type="text" class="form-control input-sm" name="faxNo"  ng-model="LeadMasterData.faxNo"  id="faxNo"  />
		        </div>
		       </div>
		         </fieldset>
		     </div>
		    </div>


		    <div class="wrapper-md" >
			 <div class="panel panel-default">
			  <section widget-grid id="widget-grid">
			   <div class="row ">
			    <article class="col-sm-12">
			     <div>
			      <div class="" st-table="displayedCollection" st-safe-src="rowCollection">
			       <div class="widget-body no-padding ">
			        <div class=" ">
			         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
			          <thead class="dataTables-Main-Head">
			           <tr>
			            <th class="width_1 text-center" >Select</th>
			             <th class="width_1 text-center" >S.No</th>
			            <th class="width_20 text-center" >POL</th>
			            <th class="width_20 text-center" >POD</th>
			            <th class="width_30 text-center">Payer</th>
			            <th class="width_5 text-center">Email Id</th>
			           </tr>
			          </thead>
			          <tbody class="dataTables-Main-Body">
			           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"  
			           ng-repeat="leadVoyage in displayedCollection track by $index">
			            <td class="width_1 text-center">
			             <label class="i-checks m-b-none">
			              <input type="checkbox" class="bulk-delete" name="post[]" 
			              ng-model="leadVoyage.checked">
			              <i></i>
			             </label>
			            </td>
			             <td class="width_1 text-center">
								{{$index+1}}
			            </td>
			            <td class="width_20 text-center">
			 			<div class="col-md-6" style="width: 100%">
			 			 <selectivity list="portList" property="leadVoyage.polCode" 
			 			 id="polCode{{$index}}" ></selectivity>
			        	      		  </div>
			            </td>
			             <td class="width_20 text-center">
			      		  <div class="col-md-6" style="width: 100%">
							 <selectivity list="portList" property="leadVoyage.podCode" 
							 id="podCode{{$index}}" ></selectivity>
			     		 </div>
			            </td>
			             <td class="width_20 text-center">
			 			<div class="col-md-6" style="width: 100%">
			 			 <selectivity list="payerList" property="leadVoyage.payerCode" 
			 			 id="payerCode{{$index}}"></selectivity>
			      		  </div>
			            </td>
			            <td class="width_20  text-center">
							<input type="text" class="form-control input-sm" name="Email1"
			        		  ng-model="leadVoyage.email" >
			            </td>
			           </tr>
			            </tbody>
			         </table>
			         <table class="odd table-hover ">
			         <tfoot>
			           <tr>
			           	<td class="width_100">
			           		<button data-ng-click="addRow()" class="btn btn-primary" type="button">
			                <i class="fa fa-plus"></i> Add Row</button>
			                <button ng-click="deleteAll()" class="btn btn-danger" type="button">
			                <i class="fa fa-trash-o"></i> Delete Row</button>
			           	</td>
			           </tr>
			           </tfoot>
			         </table>
			        </div>
			       </div>
			      </div>
			     </div>
			    </article>
			   </div>
			  </section>
			 </div>
			</div>
		  	<div class="form-actions padding-top-10">
			    <div class="row">
				    <div class="col-md-12">
					    <button class="btn btn-danger" type="reset" ng-click="cancel()"> <i class="fa fa-arrow-left"></i> Back</button>
					    
					    <button class="btn btn-success"  ng-click="submit(LeadMasterForm,LeadMasterData,displayedCollection,tabs);">
					        <i class="fa fa-arrow-right"></i>
					        Save And Continue 
					     </button>
				  	</div>
			    </div>
		    </div>
  		</form>
  	</div>
  	</tab>
    
    <tab  heading="{{tabs[1].title}}" active="tabs[1].active" disabled="!isActive">
    <div class="panel-body"  ng-hide="isShow">
	<form class="form-horizontal ng-pristine ng-pending" name="LeadCommForm">
		<div class="row">
	    <div class="col-sm-12 col-md-12 col-lg-6">
	      <div class="row">
	      <fieldset ng-disabled="status == '3'">
	      <div class="form-group">
	        <label class="col-md-4 control-label">Meeting/Call Date
	         <span style="color: red;">*</span>
	         </label>
	        <div class="col-md-5">
	        <bootstrapdatetimepicker  property="CommDetail.meetCallDate" id="meetCallDate"></bootstrapdatetimepicker>
	        </div>
	       </div>
	       
	       <div class="form-group">
	        <label class="col-md-4 control-label">Communication
	        </label>
	        <div class="col-md-8" style="padding-top:4px;">
	        <div class="radio radio-inline" style="padding-left: 0px;">
	        <label class="i-checks">
	        <input type="radio" class="radiobox style-0" ng-model="CommDetail.leadCommunicate" name="isPhone" id="isPhone" value="0" />
	        <i></i>
	        Phone 
	        </label>
	        </div>
	       
	        <div class="radio radio-inline">
		        <label class="i-checks">
		        <input type="radio" class="radiobox style-0" ng-model="CommDetail.leadCommunicate" name="isPhone" id="isPhone" value="1" />
		        <i></i>
		        In Person
		        </label>
	       </div>
	       <div class="radio radio-inline">
		        <label class="i-checks">
		        <input type="radio" class="radiobox style-0" ng-model="CommDetail.leadCommunicate" name="isPhone" id="isPhone" value="3" />
		        <i></i>
		        Email
		        </label>
	       </div>
	       <div class="radio radio-inline">
		        <label class="i-checks">
		        <input type="radio" class="radiobox style-0" ng-model="CommDetail.leadCommunicate" name="isPhone" id="isPhone" value="2" />
		        <i></i>
		        General Feedback
		        </label>
	       </div>
	       </div>
	       </div>
	       <div class="form-group">
	        <label class="col-md-4 control-label">
	         Subject
	        </label>
	        <div class="col-md-5">
	         <input type="text" class="form-control input-sm" name="subject" id="subject"  ng-model="CommDetail.subject" />
	        </div>
	       </div>
	       
	       <div class="form-group">
	        <label class="col-md-4 control-label">
	         Next FollowUp Date
	        </label>
	        <div class="col-md-5">
	        <bootstrapdatetimepicker  property="CommDetail.nextFollowUpDate" id="nextFollowUpDate"></bootstrapdatetimepicker>
	        </div>
	       </div>
	       <div class="form-group">
	        <label class="col-md-4 control-label">Assigned To
	         </label>
	        <div class="col-md-5" >
	         <input type="text" class="form-control input-sm" 
	          ng-model="CommDetail.assignedName" name="assignTo" id="assignTo" 
	          typeahead="r.text as r.text for r in employeeList| filter:$viewValue |limitTo:10"  
	          typeahead-min-length='1' typeahead-input-formatter="formatLabel($model)"/>
	        </div>
	       </div>
	      </fieldset>
	      </div>
	     </div>
	     
	       <div class="col-sm-12 col-md-12 col-lg-6">
	      <div class="row">
	      <fieldset ng-disabled="status == '3'">
	       <div class="form-group">
	        <label class="col-md-4 control-label">Referral Source
	         <span style="color: red;">*</span>
	        </label>
	        <div class="col-md-5">
	        
	        <input type="text" class="form-control input-sm" ng-model="CommDetail.referral" name="referral" id="referral"  
	          typeahead="r.text as r.text for r in referralList| filter:$viewValue |limitTo:10" typeahead-min-length='1'   />
	          
	          <!-- <input type="text" class="form-control input-sm"  ng-model="CommDetail.referral" name="referral" message-id="referral" 
	          id="referral" validator="required"  valid-method="submit"  /> -->
	       </div>
	       </div>
	       
	         <div class="form-group">
	        <label class="col-md-4 control-label">Direction
	        </label>
	        <div class="col-md-8 padding-top-0">
		        <div class="radio radio-inline padding-left-0">
			        <label class="i-checks">
			        <input type="radio" class="radiobox style-0" ng-model="CommDetail.leadBound" name="isBound" id="isBound" value="0" />
			        <i></i>
			        Inbound
			        </label>
		        </div>
		        <div class="radio radio-inline">
			        <label class="i-checks">
			        <input type="radio" class="radiobox style-0" ng-model="CommDetail.leadBound" name="isBound" id="isBound" value="1" />
			        <i></i>
			        Outbound
			        </label>
		        </div>
	        </div>
	       </div>
	         
	       <div class="form-group">
	        <label class="col-md-4 control-label">
	         Message
	        </label>
	        <div class="col-md-5">
	         <textarea ng-model="CommDetail.message"  id="message" name="message" class="custom-scroll width_100 textareath" rows="5"></textarea>
	        </div>
	       </div>
	      
	      </fieldset>
	      </div>
	     </div>
	     
	     </div>
     </form>
 	</div>   
  <div class="panel-body"  ng-hide="!isShow">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
		<div class="wrapper-md" >
		 <div class="panel panel-default">
		  <section widget-grid id="widget-grid">
		   <div class="row ">
		    <article class="col-sm-12">
		     <div>
		      <div class="" st-table="displayedCollectionFollowup" st-safe-src="rowCollectionFollowup">
		       <div class="widget-body no-padding ">
		        <div class=" ">
		         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
		          <thead class="dataTables-Main-Head">
		           <tr>
		            <th class="width_5 text-center">Meeting/Call Date</th>
		             <th class="width_5 text-center">Referral Source</th>
		            <th class="width_5 text-center">Next FollowUp Date</th>
		            <th class="width_10 text-center">Communication</th>
		            <th class="width_20 text-center">Direction</th>
		            <th class="width_20 text-center">Subject</th>
		            <th class="width_20 text-center">Message</th>
		            <th class="width_15 text-center">Assigned To</th>
		            <th class="text-center  width_5">Action</th>
		           </tr>
		          </thead>
		          <tbody class="dataTables-Main-Body">
		           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"  
		           ng-repeat="leadComm in displayedCollectionFollowup track by $index">
		            <td class="width_20  text-center">
						{{leadComm.meetCallDate}}
		            </td>
		            <td class="width_20  text-center">
						{{leadComm.referral}}
		            </td>
		             <td class="width_20  text-center">
						{{leadComm.nextFollowUpDate}}
		            </td>
		            <td class="width_1 text-center">
		            	<span ng-if="leadComm.leadCommunicate == '0'">Phone</span>
					 	<span ng-if="leadComm.leadCommunicate == '1'">In Person</span>
					 	<span ng-if="leadComm.leadCommunicate == '3'">Email</span>
					 	<span ng-if="leadComm.leadCommunicate == '2'">General Feedback</span>
		            </td>
		            <td class="width_20 text-center">
		 			    <span ng-if="leadComm.leadBound == '0'">In Bound</span>
					 	<span ng-if="leadComm.leadBound == '1'">Out Bound</span>
		            </td>
		             <td class="width_20 text-center">
		      		      {{leadComm.subject}}
		            </td>
		             <td class="width_20 text-center">
		 			      {{leadComm.message}}
		            </td>
		             <td class="width_20 text-center">
		 			      {{leadComm.assignedName}}
		            </td>
		            <td class="td-actions text-center width_5" >
		             <div ng-hide="status == '3'">
		             <span>
		              <i class="fa  fa-pencil text-success text" data-ng-click="editFollowRow(leadComm,$index)"></i>
		             </span>
		             <span>
		              <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteFollow(leadComm.leadId,leadComm.leadCommId)"></i>
		             </span>
		             </div>
		             <div ng-show ="status == '3'">
		                <span>
		              <i class="fa fa-eye text-success text" data-ng-click="editFollowRow(leadComm,$index)"></i>
		             </span>
		             </div>
		            </td>
		           </tr>
		            </tbody>
		         </table>
		         <table class="odd table-hover" ng-hide="status == '3'">
		         <tfoot>
		           <tr>
		           	<td class="width_100">
		           		<button data-ng-click="comDetail()" class="btn btn-primary" type="button">
		                <i class="fa fa-plus"></i> Add FollowUp</button>
		           	</td>
		           </tr>
		           </tfoot>
		         </table>
		        </div>
		       </div>
		      </div>
		     </div>
		    </article>
		   </div>
		  </section>
		 </div>
		</div>
		</fieldset>
 	</div>
 	</div>
  </div>
 <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
      
      <div  ng-hide="!isShow">
      <button ng-show="status == '0' || status == '2'  && LeadMasterEditData.conIdEdit" 
       type="submit" ng-click="processLead(LeadMasterData.leadId,0)" class="btn btn-success" >
        	Convert TO Customer
        </button>
        <button ng-show="status == '0' || status == '2' && LeadMasterEditData.conIdEdit" 
        type="submit" ng-click="processLead(LeadMasterData.leadId,1)" class="btn btn-danger" >
        	Cancel Lead
        </button> 
        <button ng-show="status =='1' && LeadMasterEditData.conIdEdit" 
         type="submit"  ng-click="processLead(LeadMasterData.leadId,2)" class="btn btn-success" >
        	Reopen Lead
        </button> 
        <button class="btn btn-danger" type="reset"  ng-click="cancel()">
        <i class="fa fa-arrow-left"></i>
        Back To List
       </button>
       </div>
       
       <!-- For Lead Communication Detail Manipulation -->
       <div  ng-hide="isShow">
       <div ng-hide="status == '3'">
        <button  ng-model="add" class="btn btn-success" type="submit"  ng-click="submitDetail(CommDetail)" class="btn btn-success" >
        <i class="fa fa-save"  ></i>
        Save
       </button>
        <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancelLead()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
       </div>
       <div ng-show="status == '3'">
        <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancelLead()">
        <i class="fa fa-arrow-left"></i>
        	Back To List
       </button>
       </div>
       </div>
      </div>
      </div>
      </div>
      </tab>
  </tabset>
  
      
<!--  </div>
</div>
</div> -->

</div>
</div>
