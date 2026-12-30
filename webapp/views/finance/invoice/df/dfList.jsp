<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="panel panel-default">
    <div class="form-body form-horizontal">
  <!--      <div class="row m-t-sm">
        
        <div class="col-sm-12 col-md-12 col-lg-12">
         <div class="col-sm-12 col-md-3 col-lg-3">
          <fieldset>
           <div class="form-group">
            <label class="col-md-5 control-label  vessel-text">LPO No.</label>
            <div class="col-md-7">
             <selectivity list="reverseLpoList" property="reverseLpoNo" id="reverseLpoNo"></selectivity>
            </div>
           </div>
           
          </fieldset>
         </div>
         <div class="col-sm-12 col-md-3 col-lg-3">
          <fieldset>
           <div class="form-group">
           
       
            <button class="btn btn-success" type="button" data-ng-click="reverseLpo(reverseLpoNo);">
            Reverse
            </button>
            	<button class="btn btn-primary" type="button"
					data-ng-click="copyLPO(reverseLpoNo);">
					Copy LPO
				</button>
           </div>
          </fieldset>    
          
         </div>
         
         
          <div class="col-sm-12 col-md-3 col-lg-3">
          <fieldset>
           <div class="form-group">
            <label class="col-md-5 control-label  vessel-text">Find LPO</label>
            <div class="col-md-7">
            <input type="text" data-ng-model="lpo.LpoNo"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
							
            </div>
           </div>
           
          </fieldset>
         </div>
         
         <div class="col-sm-12 col-md-3 col-lg-3">
          <fieldset>
           <div class="form-group">
           
           <button class="btn btn-success" type="button" data-ng-click="search(lpo.LpoNo);">
            Search
            </button>
          
           </div>
          </fieldset>    
          
         </div>
        </div>
       </div> -->
      </div> 
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
       </th>
       <th class="sorting" st-sort="voyage_id">Voyage</th>
       <th class="sorting" st-sort="sector_id">Sector</th>
       <th class="sorting" st-sort="startport">Startport</th>
       <th class="sorting" st-sort="mlo">Mlo</th>
              <th class="sorting" st-sort="slot">Slot</th>
              <th class="sorting" st-sort="subslot">Subslot</th>
                     <th class="sorting" st-sort="saildate">Sail Date</th>
                                                        <th class="sorting" st-sort="remark">Remarks</th>
                             <th class="sorting" st-sort="invoice_no">Invoice No</th>
       
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="tfData in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
        <!-- <td><span ng-if="objPuInvHdrLstBean.urIsView=='t'">
       <a ng-click="view(objPuInvHdrLstBean.lpoNo)">
   <span tooltip="{{objPuInvHdrLstBean.lpoNo}}" class="tool-tip-span font-blue">{{objPuInvHdrLstBean.lpoNo}}</span>
         </a></span>
         <span ng-if="objPuInvHdrLstBean.urIsView=='f'">
         <span tooltip="{{objPuInvHdrLstBean.lpoNo}}" class="tool-tip-span">{{objPuInvHdrLstBean.lpoNo}}</span>
         </span>
       </td> -->
              <td class="sorting ">{{tfData.voyage_id}}</td>
              <td class="sorting ">{{tfData.sector_id}}</td>
              <td class="sorting ">{{tfData.startport}}</td>
              <td class="sorting ">{{tfData.mlo}}</td>
       
       <td class="sorting ">{{tfData.slot}}</td>
       <td class="sorting ">{{tfData.subslot}}</td>
       <td class="sorting ">{{tfData.saildate}}</td>
       
              <td class="sorting " ><input type="text" data-ng-model="tfData.remarks"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input></td>
									
									<td class="sorting " ><!-- input type="text" data-ng-model="tfData.invoice_no"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input> -->
									             <selectivity list="generalList" property="tfData.invoice_no" id="invoice_no"></selectivity>
									</td>
       
       <td class=" td-actions text-center">
       <button ng-model="add" class="btn btn-success" ng-if="!edit"
	               class="btn btn-success" ng-click="save(tfData,$index)" title="Exclude">
	              <i class="fa fa-save"></i> 
	             </button>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>
 </div>
</div>