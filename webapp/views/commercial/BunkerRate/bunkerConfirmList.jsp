<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="vesselList"
									property="bunkerconfirm.vesselName"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Port</label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="portList"
									property="bunkerconfirm.portName" ></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
	</div>

	<div align="center" class="form-actions">
				<div class="row text-center">
					<div class="col-md-12 " style="left:-11% ">

						
							<button class="btn btn-success" type="button" data-ng-click="getsearchList();">
								<i class="fa fa-search"></i> Search
							</button>
					
                           <button data-ng-click="reset();" type="button"
							class="btn btn-info" tooltip="Reset">
							<i class="fa fa-undo"></i> Reset
						</button>
					
					</div>
				</div>
			</div>

		</div>
	</div>




 <input type="hidden" value="F0127" id="form_code_id">
 <div class="panel panel-default" st-table="displayedBunkerConfirmCollection" st-safe-src="rowBunkerConfirmCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	 <div class="row  m-n">
	  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
	   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
	  </div>
	  <div class="col-md-6 text-right padding-right-0">
	   <div class="row">
	    <div class="col-md-6 p-r-3">
	     <div class="btn btn-sm btn-info">
	      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
	       <i class="fa fa-font"></i>
	      </span>
	      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
	       <i class="fa fa-plus"></i>
	      </span>
	      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
	       <i class="fa fa-minus"></i>
	      </span>
	     </div>
	     <button class="btn btn-sm btn-info" ng-click="refresh()">
	      <i class="icon-refresh"></i>
	     </button>
	     </div>
	    <div class="col-md-6  p-l-0">
	       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
	    </div>
	   </div>
	  </div>
	 </div>
	</div>
    <div class="panel panel-default">
      <div class="panel-body float-left padding-0">  	
	   <div class="table-responsive ">
	    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th class="width_1"></th>
	       <th class="sorting width_5 text_center" st-sort="bunkerConfirmNo">Reference ID</th>
	       <th class="sorting width_5" st-sort="quotationId">Quotation Id	</th>
	       <th class="sorting width_8" st-sort="bunkerRequestNo">Bunker Request No</th>
	       <th class="sorting width_12" st-sort="supplierName">Supplier Name</th>
	       <th class="sorting width_5" st-sort="qdate">Quotation Date</th>
	        <th class="sorting width_8" st-sort="vesselName">Vessel</th>
	         <th class="sorting width_8" st-sort="voyage">Voyage</th>
	       <th class="sorting width_4"  >Fuel oil Rate</th>
	       <th class="sorting width_4"  >Gas Oil Rate</th>
	        <th class="sorting width_4"  >LSMGO Rate</th>
	        <th class="sorting width_4" >VLSFO Rate</th>
	        <th class="sorting width_4" >ULSFO Rate</th>
	        <th class="sorting width_4" >Survey Req</th>
	        <th class="text-center width_5">Action</th>
	      </tr>
	     </thead>	     
	     <tbody>
	     <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" 
	     	ng-repeat="objItem in displayedBunkerConfirmCollection" class="bunker_type_cls">
	         <td class="width_1"></td>	        
		     <td class="sorting width_5">
	      			<a tooltip="{{objItem.bunkerConfirmRefNo}}" class="tool-tip-span font-blue" data-ng-bind="objItem.bunkerConfirmRefNo" data-ng-click="printBunkerConfirmList(objItem.bunkerConfirmRefNo,objItem.bunkerRequestNo,objItem.quotationId)"></a>
		     </td>
		     <td class="width_5" ng-bind="objItem.quotationId"></td>
		     <td class="width_8" ng-bind="objItem.bunkerRequestNo"></td>     
		     <td class="width_12"  ng-bind="objItem.supplierName"></td>
		     <td class=" width_5"  ng-bind="objItem.qdate"></td>
		     <td class="width_8"  ng-bind="objItem.vesselName"></td>
		     <td class="width_8"  ng-bind="objItem.voyage"></td>
		     <td class="text-right width_4" ng-bind="objItem.fuelOilLsRate | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.gasRate | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.lsMgoRate | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.fuelOilVlsRate | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.fuelOilUlsRate | number : 2"></td>
		     <!-- <td class="text-right width_4" ng-bind="objItem.bunkerRateList[0] | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.bunkerRateList[1] | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.bunkerRateList[2] | number : 2"></td>
		     <td class="text-right width_4" ng-bind="objItem.bunkerRateList[3] | number : 2"></td> -->

								<td class=" td-actions text-center">
									<button class="btn btn-success" type="button"
										data-ng-click="reqSurvey(objItem);" ng-if="objItem.bunkerSurveyCode==null || objItem.bunkerSurveyCode==''">
										<i></i>Yes
									</button>
								</td>

								<td class="td-actions text-center width_5">
		     	<security:authorize access="hasRole('F0127_${send_mail}')">
				<span class="edit-button  padding-right-5" data-ng-click="sendMail(objItem)" data-tooltip="Send Mail">
		         <i class="icon-envelope red"></i>
		        </span>
		         </security:authorize>
	      	 </td>
	      	
	     </tr>
	      <tr x-ng-show="showEmptyLabel">
	       <td colspan="9">No Records Found</td>
	      </tr>
	      </tbody>
	      </table>
	   </div>
	   <footer class="panel-footer">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
	   <div class="form-actions">
	     <div class="row">
	      <div class="col-md-12">
	          <button class="btn btn-danger" ng-click="cancelConfirm()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	      </div>
	     </div>
	    </div>
	  </div> <!-- /panel-body -->
	</div> <!-- /panel, panel-default -->
 </div>
</div>
