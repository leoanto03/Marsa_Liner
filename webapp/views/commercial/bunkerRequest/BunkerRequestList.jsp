<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%-- <security:authorize access="hasRole('F0128_S')" var="isSearch" />
<security:authorize access="hasRole('F0128_A')" var="isAdd" /> --%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
   
   <div class="panel-body">
     
   <div class="form-body form-horizontal">
			<div class="row m-t-sm">				
				<div class="col-sm-12 col-md-12 col-lg-11 ">
					<button class="btn btn-primary pull-right" type="button"
						data-ng-click="viewArrangedList();">
						Arranged List
					</button>
				</div>
			</div>
		</div>
		
   <form class="form-horizontal" novalidate>
   	<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Request From Date</label>
									<div class="input-group input-append date"
										id="fromDate">
										<input type="text" class="form-control input-sm"
											name="fmDate" id="fmDate"
											ng-model="bunkerRequestData.fmDate" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div> 
								</div>
							</div>
							
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Request To Date</label>
									<div class="input-group input-append date"
										id="toDate">
										<input type="text" class="form-control input-sm"
											name="tDate" id="tDate"
											ng-model="bunkerRequestData.tDate" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div> 
								</div>
							</div>
							
							<!-- <div class="pull-right"> -->
							<div class="row text-center">
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
								
								<button id="exportXl" class="btn btn-primary" data-ng-click="Export(bunkerRequestData)" type="button">												<i class="fa fa-print"></i> Export
											</button>
							 <a id="tbExcelExport" style="display:none" ng-href={{bunkerRequestData.filePath}} download={{bunkerRequestData.fileName}}></a>				
								</div>
							</div>
							</div>
							</fieldset>
						</div>
					</div>
					</form>
					</div>
						
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1" style="border:0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting " st-sort="requestNo">Req Number</th>
       <th class="sorting " st-sort="requestDateforSorting">Req Date</th>
       <th class="sorting " st-sort="requestDate">Vessel</th>
      <th class="sorting " st-sort="voyage">Voyage</th>
      <th class="sorting " st-sort="requiredDate">Required Date</th>
      <th class="sorting " st-sort="placeofSupply">Place of Supply</th>
       <th class="sorting " st-sort="vesselPosition">Vessel Position</th>
        <th class="sorting " st-sort="vesselPosition">Status</th>
             <th>Action</th>
             <!-- <th>Change</th> -->
             
            
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="bunker_type_cls">
      <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
<!--        <td class="sorting width_10">{{objItem.requestNo}}</td> -->
       <td><a ng-click="view(objItem.requestNo)">
		             <span tooltip="{{objItem.requestNo}}" class="tool-tip-span font-blue">{{objItem.requestNo}}</span>
		         </a>
       </td>
       <td class="sorting width_10">{{objItem.requestDate}}</td>
         <td class="sorting width_10">{{objItem.vessel}}</td>
       <td class="sorting width_10">{{objItem.voyage}}</td>
       <td class="sorting width_10">{{objItem.requiredDate}}</td>
       <td class="sorting width_12">{{objItem.placeofSupply}}</td>
       <td class="sorting width_20">{{objItem.vesselPosition}}</td>
       <td class="sorting width_9">{{objItem.bunkerQuo}} </td>
      
      <!--  <td class="td-actions text-center width_7" style="border:0px solid Red"> -->
      
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editBunker(objItem.requestNo,objItem.bunkerApp)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.requestNo,$index)"></i>
         </span>
        </security:authorize>
         <security:authorize access="hasRole('${form_code}_${approve}')">
         <span data-ng-if="objItem.aproveMail === 'N' "  tooltip="Approve" class="tool-tip-span font-green padding-right-8 ng-scope " data-ng-click="approveBunkerConfirm(objItem.requestNo,$index)">
		      <i class="fa fa-check-square-o  text" style="color: #10DA10;"></i>
		 </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${send_mail}')">
	    <span data-ng-if="objItem.aproveMail === 'Y'" tooltip="Send Price Enquiry" class="tool-tip-span font-blue" data-ng-click="sendEmailPopup(objItem.requestNo)">
	        <i class="fa fa-envelope text-primary"></i>
	    </span>
		</security:authorize>
       </td>
      
      
      
      
      
       <%--  <td class=" td-actions text-center">
     
         <security:authorize access="hasRole('F0128_M')">
        <span class="edit-button  padding-right-5" data-ng-click="editBunker(objItem.requestNo,objItem.bunkerApp)" tooltip="Edit Row">
         <i class="fa  fa-pencil text-success text"></i>
        </span>
         </security:authorize> 
          <security:authorize access="hasRole('F0128_D')">
        <span class="delete-button" data-ng-click="deleteRow(objItem.requestNo,$index)" tooltip="Delete Row">
         <i class="fa fa-trash-o text-danger-dker text"></i>
         
     
        </span>
         </security:authorize> 
      
       </td> --%>
       <!-- <td>
       <button class="btn btn-info" style="button-color:blue"  ng-if="objItem.bunkerApp == 'Approve'"  ng-click="unLock(objItem.requestNo)" type="submit">
         
           Un Lock
          </button>
            <button class="btn btn-info"   ng-if="objItem.bunkerApp != 'Approve'"  ng-click="arrReq(objItem.requestNo)" type="submit">
         Approve		
           
          </button>
        
          </button>
          
        </td> -->
       
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
      
  
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>					
  </div>
 </div>
</div>
