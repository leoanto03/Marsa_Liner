<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>


.panel-default-list .panel-body, .panel-default-form .panel-body
{

border: 0px #b9e4de; 
}


</style>
<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list  font-bold">
  	
   <%@include file="/views/layout/panel-header.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id">
  </div>

<div class="panel-body float-left padding-0">
    	<div class="panel panel-default">
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-6 col-md-6 col-lg-6" style = "margin-left: 226px;">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Vessel</label>
							<div class="col-md-6">
				<selectivity  list="vesselList" property="BillOfLaddingBean.vesselId" id="vesselId"></selectivity>
							</div>
						</div>									
					</fieldset>
			
					<fieldset>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-6">
								 <selectivity  list="voyageList" property="BillOfLaddingBean.voyageNo" id="voyageNo"></selectivity>
							</div>
						</div>				
					</fieldset>
					<fieldset>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">BL No.</label>
							<div class="col-md-6">
							<input type="text" class="form-control input-sm" name="blNo" 
										id="blNo"
										ng-model="BillOfLaddingBean.blNo" >
								 <!-- <selectivity  list="blnoList" property="BillOfLaddingBean.blNo" id="blNo"></selectivity> -->
							</div>
						</div>		
				<div class="form-group hidden-group">
  <label class="col-md-5 control-label">Customer</label>
  <div class="col-md-6">
    <selectivity list="customerList" property="BillOfLaddingBean.customerCode" id="customerList"></selectivity>
  </div>
</div>
				
								
					</fieldset>
					</div>
			
<!-- 				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<div class="form-group">
						<label class="col-md-5 control-label">Quotation No</label>
						<div class="col-md-6">
							<input type="text" data-ng-model="invoiceViewHeader.quationNo"
								class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
						</div>
					</div>
		

				</div> -->
			</div>
		</div>
		<div align="center">
			<div class="row panel-body">
				<div class="col-md-12 ">
				<security:authorize access="hasRole('${form_code}_${search}')">
					<button class="btn btn-success" type="button"
						data-ng-click="search();">
						<i class="fa fa-search"></i> Search
					</button>	
					
					<button class="btn btn-primary" type="button"
        data-ng-click="downloadPdf()">
    <i class="fa fa-download"></i> PDF Export
</button>
					
					<!-- <button class="btn btn-primary" type="button"
        data-ng-click="downloadExcel();">
    <i class="fa fa-download"></i> Excel Export
</button> -->
							
		<!-- 		     <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"> </i>Reset
					 </button>	 -->	
					 
					 
					 			 
</security:authorize>
				</div>
			</div>
		</div>
	</div>
	  <div class="table-responsive ">
 <table class="table table-striped table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th class="width_1">
	        <label class="i-checks m-b-none">
	         <input type="checkbox" ng-model="objTranslationItem.selected" name="post[]">
	         <i></i>
	        </label></th>
       <th class="sorting width_15" st-sort="billNo">BL NO</th>
       <th class="sorting width_15" st-sort="billDate">BL DATE</th>
       <th class="sorting width_15" st-sort="vessel">VESSEL</th>
         <th class="sorting width_15" st-sort="voyage">VOYAGE</th>
                <th class="sorting width_15" st-sort="pol">POL</th>
                       <th class="sorting width_15" st-sort="pod">POD</th>
       <th class="sorting width_15" st-sort="mloName">CUSTOMER </th>
       <th class="sorting width_15" st-sort="loading">Loading</th>
     <th class="text-center">Action</th> 
      </tr>
      <tr>
<th></th>
<th>
<input st-search="billNo" placeholder="Bill No" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="billDate" placeholder="Bill Date" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="vessel" placeholder="vessel" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="voyage" placeholder="voyage" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="pol" placeholder="pol" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="pod" placeholder="pod" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="mloName" placeholder="mloName" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="loading" placeholder="loading" class="input-sm form-control" type="search" />
</th>
<th></th>
</tr>
     </thead>
      <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
 <!--         <td><span>
       <a  class="text-u-l" data-ng-click="editRow(objTranslationItem.billNo)">{{objTranslationItem.billNo}}</a>
       </span>
       </td> -->
       
        <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" ng-model="objTranslationItem.selected" name="post[]"> <i></i>
       </label></td>
       <td><a ng-click="viewRow(objTranslationItem,$index)">
               <span tooltip="{{objTranslationItem.billNo}}" class="tool-tip-span font-blue">{{objTranslationItem.billNo}}</span>
           </a>
       </td>
       <td>{{objTranslationItem.billDate}}</td>
       <td>{{objTranslationItem.vessel}}</td>
             <td>{{objTranslationItem.voyage}}</td>
                     <td>{{objTranslationItem.pol}}</td>
                             <td>{{objTranslationItem.pod}}</td>
                   <td>{{objTranslationItem.mloName}}</td>
       <td>{{objTranslationItem.loading}}</td>
         <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objTranslationItem.billNo)"></i>
          <i class="fa  fa-print text-success text" data-ng-click="print(objTranslationItem.billNo)"></i>
         </span>
        </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>